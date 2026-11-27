package fr.insa.soap;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(serviceName="analyzer")
public class AnalyserChainWS {
	@WebMethod(operationName="compare")
	public int analyser(@WebParam(name="chain") String chain) {
		return chain.length();
	}
}
