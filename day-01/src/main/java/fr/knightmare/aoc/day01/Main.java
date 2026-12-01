package fr.knightmare.aoc.day01;

import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

	@Inject
	Day01 day01;
	
	@Override
	public int run(String... args) throws Exception {

		day01.solve();
		
		return 0;
	}
	
}
