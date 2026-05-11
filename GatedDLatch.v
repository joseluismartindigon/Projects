module GatedDLatch(
input [1:0]SW,
output reg [1:0]LEDR);

	wire S, R, Rg, Sg, Qa, Qb;

	assign S = SW[0];
	assign R = !SW[0];
	assign Sg = ~(S & SW[1]);
	assign Rg = ~(R & SW[1]);
	assign Qa = ~(Sg & Qb);
	assign Qb = ~(Rg & Qa);
	
	always@(SW)
	begin
	
		LEDR[0] = Qa;
	end


endmodule

