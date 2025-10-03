import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class GradeBookTester {

	private GradeBook g1, g2;
	
	@Before
	public void setUp() throws Exception {
		g1 = new GradeBook(5);
		g1.addScore(55);
		g1.addScore(95);
		
		g2 = new GradeBook(5);
		g2.addScore(90);
		g2.addScore(80);
		g2.addScore(70);
	}

	@After
	public void tearDown() throws Exception {
		g1 = null;
		g2 = null;
	}

	@Test
	public void testAddScore() {
		//Content expected in scores1
		assertTrue(g1.toString().equals("55.0 95.0 "));

		//Content expected in scores2
		assertTrue(g2.toString().equals("90.0 80.0 70.0 "));
	}

	@Test
	public void testSum() {
		
		assertEquals(150.0, g1.sum(), 0.0001); //55.0 + 95.0
		assertEquals(240.0, g2.sum(), 0.0001); //90.0 + 80.0 + 70.0
	}

	@Test
	public void testMinimum() {
		
		assertEquals(55.0, g1.minimum(), 0.001);
		assertEquals(70.0, g2.minimum(), 0.001);
	}

	@Test
	public void testFinalScore() {
		assertEquals(95.0, g1.finalScore(), 0.0001); //150.0 - 55.0
		assertEquals(170.0, g2.finalScore(), 0.0001); //240.0 - 70.0 
	
		GradeBook g0 = new GradeBook(5);
		assertEquals(0.0, g0.finalScore(), 0.0001);
		
		
	}
	

}
