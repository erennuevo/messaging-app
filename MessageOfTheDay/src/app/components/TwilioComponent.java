package app.components;

import java.util.Base64;

import org.springframework.stereotype.Component;

import app.entities.TwilioReply;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;

@Component
public class TwilioComponent {

    private final String msgsid = "MGa9b670a79b3f4c69f0a9cf1eea091353";
    private final String acctId = "ACc1c753201352c3397027b1c3738157aa";
    private final String creds = "3b9b26bfaff710506a045f5ffec70957";
    private final String url = "https://api.twilio.com/2010-04-01/Accounts/ACc1c753201352c3397027b1c3738157aa/Messages.json";

    public TwilioReply sendSMS(String name, String quote, String cpNumber) throws Exception {
        
    	Retrofit retrofit = new Retrofit.Builder()
	               .baseUrl("http://localhost:8080")
//	               .addConverterFactory(GsonConverterFactory.create())
	               .build();

		
		byte[] encodedAuth= Base64.getEncoder().encode((acctId+":"+creds).getBytes());
		final String authorization = "Basic " + new String(encodedAuth);
		
		TwilioRequests req = retrofit.create(TwilioRequests.class);
    	
    	String message = "Hello " + name + ", " + quote;
    	
		Call<ResponseBody> call = req.testSMS("+639083079888", 	
								msgsid,
								"Twilio test",
								authorization,
								url);
		
		Response<ResponseBody> resp = call.execute();

        if (resp.code() == 201) {
            return new TwilioReply(name, message);
        } else {
        	return new TwilioReply(name, "Failed to send message");
        }
    }


}
