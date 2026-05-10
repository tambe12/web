package ds_8;

import com.sun.net.httpserver.*;

import java.io.*;
import java.net.*;


public class add_8 {
	public static void main(String[] args) {
		try {
			
		
		HttpServer server = HttpServer.create(new InetSocketAddress(8000),0);
		
		server.createContext("/add", (exchange)->{
			String query = exchange.getRequestURI().getQuery();
			
			String[] params = query.split("&");
			
			int a = Integer.parseInt(params[0].split("=")[1]);
			int b = Integer.parseInt(params[1].split("=")[1]);
			
			int result = a+b;
			
			String responseString = "Result : "+ result;
			
			exchange.sendResponseHeaders(200, responseString.length());
			OutputStream os = exchange.getResponseBody();
			os.write(responseString.getBytes());
			os.close();
		});
		
		server.createContext("/sub", (exchange)->{
			String queryString = exchange.getRequestURI().getQuery();
			
			String[] paramStrings = queryString.split("&");
			
			int a = Integer.parseInt(paramStrings[0].split("=")[1]);
			int b = Integer.parseInt(paramStrings[1].split("=")[1]);
			
			int result = a-b;
			
			String responString = "Result : "+ result;
			
			exchange.sendResponseHeaders(200,responString.length());
			OutputStream oStream = exchange.getResponseBody();
			oStream.write(responString.getBytes());
			
			oStream.close();
		});
		
		server.start();
		
		System.out.println("Server is running on http://localhost:8000");
	
	} catch (Exception e) {
		// TODO: handle exception
	}
	}
	
	
}












// to run this code, we have to change the setting of eclips as : project->properties->java compiler->errors and warnings->"Depricated and Restricted API" and make all those change to ignore or warnings. 

// then run the code. 
// to check results, visit http://localhost/add?a=20&b=20