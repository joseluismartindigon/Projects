import sys
import serial
import threading
import numpy as np
from PyQt5.QtWidgets import QApplication, QMainWindow, QVBoxLayout, QWidget, QPushButton
from pyqtgraph import PlotWidget, mkPen
import json

class SerialData:
    """Class to handle serial data input."""
    def __init__(self, port='COM6', baudrate=115200):
        self.data = {}  # Dictionary to store data for each graph
        self.running = True
        self.buffer = ""  # Buffer to accumulate incoming data
        try:
            self.ser = serial.Serial(port=port, baudrate=baudrate, timeout=0.1)
            print(f"Connected to {port}")
        except serial.SerialException as e:
            print(f"Serial Error: {e}")
            self.ser = None
            return

        self.thread = threading.Thread(target=self._receiving, daemon=True)
        self.thread.start()

    def _receiving(self):
        """Continuously read data from the serial port."""
        while self.running and self.ser and self.ser.is_open:
            try:
                chunk = self.ser.read(128).decode('utf-8')  # Read chunks of data
                if chunk:
                    self.buffer += chunk  # Accumulate data in the buffer
                    if '\n' in self.buffer:  # Check for a complete message
                        lines = self.buffer.split('\n')  # Split messages by newline
                        for line in lines[:-1]:  # Process all complete messages
                            self._process_line(line.strip())
                        self.buffer = lines[-1]  # Keep the incomplete part
            except ValueError as e:
                print(f"JSON Parsing Error: {e}")
            except Exception as e:
                print(f"Error: {e}")

    def _process_line(self, line):
        """Process a single line of JSON data."""
        print(line)
        try:
            data = json.loads(line)  # Parse the JSON data
            if data.get("cmd") == "update_response":
                self._process_update(data)
        except json.JSONDecodeError as e:
            print(f"JSON Parsing Error: {e}")

    def _process_update(self, data):
        """Process the 'update_response' command."""
        updates = data.get("updates", [])
        for update in updates:
            src = update.get("src")
            values = update.get("values", [])
            if src and values:
                if src not in self.data:
                    self.data[src] = []
                self.data[src].extend(v[0] for v in values)  # Extract the first value from each pair

    def get_data(self):
        """Return the latest data for all graphs."""
        return self.data

    def send_command(self, command):
        """Send a command to the STM32."""
        if self.ser and self.ser.is_open:
            self.ser.write(command.encode())
            print(f"Sent: {command}")
        else:
            print("Serial port not open!")

    def close(self):
        self.running = False
        if self.ser and self.ser.is_open:
            self.ser.close()


class GraphApp(QMainWindow):
    """Main application window."""
    def __init__(self):
        super().__init__()
        self.setWindowTitle("Live Serial Data")
        self.setGeometry(200, 100, 800, 600)

        self.serial_data = SerialData(port='COM6', baudrate=115200)
        self.init_ui()

        self.timer = self.startTimer(100)  # Update every 100 ms

    def init_ui(self):
        """Initialize the UI."""
        self.central_widget = QWidget()
        self.setCentralWidget(self.central_widget)
        self.layout = QVBoxLayout(self.central_widget)

        # Initialize 4 graphs
        self.graphs = {}
        self.curves = {}
        for i in range(0, 4):
            self._add_graph(f"AnalogPort{i}")

        # Add buttons
        self.putty_button = QPushButton("Update")
        self.putty_button.clicked.connect(self.send_to_stm)
        self.layout.addWidget(self.putty_button)

    def _add_graph(self, src):
        """Add a new graph for the given source."""
        graph = PlotWidget()
        graph.setBackground('k')
        graph.setTitle(f"{src}", color='w', size="12pt")
        graph.showGrid(x=True, y=True, alpha=0.3)
        graph.setLabel('left', 'Value', color='w')
        graph.setLabel('bottom', 'Time', color='w')
        curve = graph.plot([], [], pen=mkPen('c', width=2))  # Use cyan for new graphs
        self.graphs[src] = graph
        self.curves[src] = curve
        self.layout.insertWidget(0, graph)  # Insert the graph above the buttons

    def send_to_stm(self):
        """Send a command to the STM32."""
        self.serial_data.send_command("{\"cmd\":\"update_request\"}")

    def update_graphs(self, data):
        """Update graphs with new data."""
        # Add new graphs for new channels
        #for src in data.keys():
        #    if src not in self.graphs:
        #        self._add_graph(src)
        
        # Update existing graphs
        for src, values in data.items():
            if src not in self.graphs:
                continue
            x_data = np.arange(len(values))
            self.curves[src].setData(x_data, values)        


    def timerEvent(self, event):
        """Update the graphs on each timer event."""
        self.send_to_stm()
        data = self.serial_data.get_data()
        self.update_graphs(data)
        

        #for src, values in data.items():
        #    if src in self.curves:
        #        x_data = np.arange(len(values))
        #        self.curves[src].setData(x_data, values)

    def closeEvent(self, event):
        """Handle the window close event."""
        self.serial_data.close()
        super().closeEvent(event)


if __name__ == '__main__':
    app = QApplication(sys.argv)
    window = GraphApp()
    window.show()
    sys.exit(app.exec_())