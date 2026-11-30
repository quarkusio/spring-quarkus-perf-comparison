package org.acme;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.thread.Threading;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;

@SpringBootTest
@Import(ContainersConfig.class)
class SpringBoot3ApplicationTests {
	@Autowired
	Environment environment;

	@Test
	void contextLoads() {
	}

	@Test
	void virtualThreadsEnabledOnlyWithVirtualProfile() {
		assertThat(Threading.VIRTUAL.isActive(this.environment))
			.isEqualTo(this.environment.matchesProfiles("virtual"));
	}

}
