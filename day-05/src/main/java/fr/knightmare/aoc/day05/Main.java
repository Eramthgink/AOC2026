package fr.knightmare.aoc.day05;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

	@Inject
	Day05 day05;
	
	@Override
	public int run(String... args) throws Exception {

		day05.solve();
		
		return 0;
	}
	
}
