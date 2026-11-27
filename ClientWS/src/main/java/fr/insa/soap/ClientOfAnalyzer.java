package fr.insa.soap;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import fr.insa.soap.wsdltojava.AnalyserChainWS;
import fr.insa.soap.wsdltojava.Analyzer;

public class ClientOfAnalyzer {

	public static void main(String args[]) throws MalformedURLException {
		final String address = "http://localhost:8089/analyzer";
		
		final URL url = URI.create(address).toURL();
		
		final Analyzer service = new Analyzer(url);
		
		final AnalyserChainWS port = service.getPort(AnalyserChainWS.class);
		
		String chain = "aaaaaaa";
		System.out.println("The size of the string " + chain + " is " + port.compare(chain));
	}
}
