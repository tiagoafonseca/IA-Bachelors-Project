package controllers;

import nn.SimpleFeedforwardNeuralNetwork;
import space.Board;
import space.Commons;

public class RedeNeural implements GameController {

	SimpleFeedforwardNeuralNetwork rede;
	Board board;
	
	public RedeNeural() {
		rede = new SimpleFeedforwardNeuralNetwork(Commons.STATE_SIZE, 10, 4);
		rede.initializeWeights();
		board.run();
	}
	
	@Override
	public double[] nextMove(double[] currentState) {
		double[] move = rede.nextMove(currentState);
		return move;
	}
	
	
	
	

}
