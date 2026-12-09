package pl.meridianstudio.kalendano;

import org.springframework.boot.SpringApplication;

public class TestKalendanoApplication {

	public static void main(String[] args) {
		SpringApplication.from(KalendanoApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
