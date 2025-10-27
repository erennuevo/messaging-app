package app.components;

import javax.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entities.Quote;
import app.repositories.QuoteRepository;


@Component
public class QuoteInitializer 
{
	@Autowired
	private QuoteRepository quoteRepo;
	
	@PostConstruct
	public void init()
	{
		if (quoteRepo.count()==0)
		{
			Quote quote = makeQuote("Happiness depends upon ourselves.", "happy");
			quoteRepo.save(quote);
			
			quote = makeQuote("Don't forget to smile today!", "happy");
			quoteRepo.save(quote);
			
			quote = makeQuote("Remember the good in the world.", "happy");
			quoteRepo.save(quote);
			
			quote = makeQuote("It's okay not to be okay.", "sad");
			quoteRepo.save(quote);
			
			quote = makeQuote("Grief is the price we pay for love.", "sad");
			quoteRepo.save(quote);
			
			quote = makeQuote("Life doesn't stop for anybody.", "sad");
			quoteRepo.save(quote);
			
			quote = makeQuote("There will be better days.", "encouraging");
			quoteRepo.save(quote);
			
			quote = makeQuote("You are stronger than yesterday.", "encouraging");
			quoteRepo.save(quote);
			
			quote = makeQuote("You have come so far.", "encouraging");
			quoteRepo.save(quote);
			
			quote = makeQuote("Live life to the fullest.", "generic");
			quoteRepo.save(quote);
			
			quote = makeQuote("It is what it is.", "generic");
			quoteRepo.save(quote);
			
			quote = makeQuote("Seize new opportunities.", "generic");
			quoteRepo.save(quote);
		}
	}

	public Quote makeQuote(String message, String category)
	{
		Quote quote = new Quote();
		quote.setMessage(message);
		quote.setCategory(category);
		
		return quote;
	}
}
