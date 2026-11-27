package fr.insa.soap;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import com.dataaccess.webservicesserver.NumberConversion;
import com.dataaccess.webservicesserver.NumberConversionSoapType;

public class WebServiceClient {
	
	public static void main(String args[]) throws MalformedURLException {
		final String address =  "https://www.dataaccess.com/webservicesserver/numberconversion.wso";
		final URL url = URI.create(address).toURL();
		
		final NumberConversion service = new NumberConversion(url);
		
		final NumberConversionSoapType port = service.getPort(NumberConversionSoapType.class);
		
		BigInteger number = BigInteger.valueOf(1295283);
		
		System.out.println("The integer " + number + " in words is " + port.numberToWords(number));
		
		BigDecimal decimal = BigDecimal.valueOf(1295.38);
		
		System.out.println("The decimal " + decimal + " in dollars is " + port.numberToDollars(decimal));
	}
}
