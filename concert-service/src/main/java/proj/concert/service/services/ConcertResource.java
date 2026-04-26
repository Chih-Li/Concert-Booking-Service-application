package proj.concert.service.services;

import javax.persistence.EntityManager;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import proj.concert.service.domain.Concert;
import java.util.List;


@Path("/concert-service")
public class ConcertResource {
	
	@GET
	@Path("/concerts")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getConcerts() {
		EntityManager em = PersistenceManager.instance().createEntityManager();
		try {
			em.getTransaction().begin();
			
			List<Concert> concertList = em.createQuery("SELECT c FROM Concert c", Concert.class).getResultList();
			if (concertList == null) {
				return Response.status(404).build();
			}
			return Response.ok(concertList).build();
		}
		finally {
			em.close();
		}
		
		// Authenticated user end-point to reserve tickets (PESSIMESTIC_WRITE)
		// End point to check avail seats FOR a specific concert - all users (PESSIMESTIC_WRITE // Optimistic lock)
		// allow authenticated users to subscribe
		// Async function to calculate capacity warning, called per reservation
		// AUTH users to view their own reservations
		// End point for users to log in to BECOME authenticated
		
		
		
		
		
	}

    // TODO Implement this.

}
