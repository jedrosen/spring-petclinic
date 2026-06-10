/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.vet;

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for {@link Vet} specialty-related methods and {@link Specialty}.
 */
class VetSpecialtyTests {

	@Test
	void shouldHaveNoSpecialtiesInitially() {
		Vet vet = new Vet();
		assertThat(vet.getNrOfSpecialties()).isZero();
		assertThat(vet.getSpecialties()).isEmpty();
	}

	@Test
	void shouldAddSpecialty() {
		Vet vet = new Vet();
		Specialty radiology = new Specialty();
		radiology.setName("radiology");
		vet.addSpecialty(radiology);

		assertThat(vet.getNrOfSpecialties()).isEqualTo(1);
		assertThat(vet.getSpecialties()).hasSize(1);
		assertThat(vet.getSpecialties().get(0).getName()).isEqualTo("radiology");
	}

	@Test
	void shouldReturnSpecialtiesSortedByName() {
		Vet vet = new Vet();

		Specialty surgery = new Specialty();
		surgery.setName("surgery");

		Specialty dentistry = new Specialty();
		dentistry.setName("dentistry");

		Specialty radiology = new Specialty();
		radiology.setName("radiology");

		vet.addSpecialty(surgery);
		vet.addSpecialty(dentistry);
		vet.addSpecialty(radiology);

		List<Specialty> sorted = vet.getSpecialties();
		assertThat(sorted).extracting(Specialty::getName).containsExactly("dentistry", "radiology", "surgery");
	}

	@Test
	void shouldNotAddDuplicateSpecialty() {
		Vet vet = new Vet();
		Specialty radiology = new Specialty();
		radiology.setId(1);
		radiology.setName("radiology");
		vet.addSpecialty(radiology);
		vet.addSpecialty(radiology);

		assertThat(vet.getNrOfSpecialties()).isEqualTo(1);
	}

}
