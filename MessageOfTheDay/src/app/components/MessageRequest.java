package app.components;



import app.rest.controllers.QuoteDto;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface MessageRequest 
{
	@POST("http://localhost:9999/messageServer/getQuote")
    Call<QuoteDto> getQuote(@Body QuoteDto parameterObject);
}
