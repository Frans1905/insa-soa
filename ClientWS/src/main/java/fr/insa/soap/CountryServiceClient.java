package fr.insa.soap;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

import org.oorsprong.websamples.CountryInfoService;
import org.oorsprong.websamples_countryinfo.CountryInfoServiceSoapType;

public class CountryServiceClient {
	
	public static void main(String args[]) throws MalformedURLException {
		final String address =  "http://webservices.oorsprong.org/websamples.countryinfo/CountryInfoService.wso";
		final URL url = URI.create(address).toURL();
		
		final CountryInfoService service = new CountryInfoService(url);
		
		final CountryInfoServiceSoapType port = service.getPort(CountryInfoServiceSoapType.class);
		
		String country = "Croatia";
		
		System.out.println("The ISO code of " + country + " is " + port.countryISOCode(country));

	}
}
