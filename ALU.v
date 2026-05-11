module ALU32(input [31:0] A,
			input [31:0] B,
			input [1:0] ALUControl,
			output [31:0] Result,
			output        Cout);
			
	wire [31:0] orOut;		
	wire [31:0] andOut;
	wire [31:0] notOut;
	wire [31:0] mux2Out;
	wire [31:0] sumOut;
 	
	Or32 theOrer(.A(A),
				.B(B),
				.orOut(orOut));
	
	And32 theAnder(.A(A),
				.B(B),
				.andOut(andOut));
				
	Not32 theNotter(.A(B),
					.NotA(notOut));
					
	Mux322to1 Mux2(.A(B),
					.B(notOut),
					.select(ALUControl[0]),
					.muxOut(mux2Out));
					
	Adder32 theAdder(.A(A), 
					.B(mux2Out), 
					.Cin(ALUControl[0]),
					.Sum(SumOut), 
					.Cout(Cout));
					
	Mux324to1 Mux4(.A(SumOut), 
					.B(SumOut),
					.C(andOut), 
					.D(orOut), 
					.select(ALUControl),
					.muxOut(Result));				
					
endmodule			
module Adder32( input  [31:0] A,
				input  [31:0] B,
				input         Cin,
				output [31:0] Sum,
				output reg    Cout);
				
	reg [32:0] intSum;
	
	always@(*)
	begin
		intSum = A + B + Cin;
		Cout = intSum[32];
	end
	
	assign Sum = intSum[31:0];
endmodule

module Or32( input [31:0] A,
			input [31:0] B,
			output [31:0] orOut);
			
	assign orOut = A | B;
endmodule

module And32( input [31:0] A,
			input [31:0] B,
			output [31:0] andOut);
			
	assign andOut = A & B;
endmodule

module Mux324to1 (input [31:0] A,
					input [31:0] B,
					input [31:0] C,
					input [31:0] D,
					input [1:0] select,
					output reg [31:0] muxOut);
					
	always@(*)
	begin
		case(select)
		2'b00: muxOut = A;
		2'b01: muxOut = B;
		2'b10: muxOut = C;
		2'b11: muxOut = D;
		default: muxOut = 32'bx;
		endcase
	end
endmodule
	
module Mux322to1 (input [31:0] A,
					input [31:0] B,
					input        select,
					output reg [31:0] muxOut);
					
	always@(*)
	begin
		case(select)
		1'b0: muxOut = A;
		1'b1: muxOut = B;
		default: muxOut = 32'bx;
		endcase
	end
endmodule

			output [31:0] notA);
module Not32(input [31:0] A,

	assign notA = ~A;
endmodule
