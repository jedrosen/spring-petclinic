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
package org.springframework.samples.petclinic.owner;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Unit tests for {@link Owner}.
 */
class OwnerTests {

	private Owner owner;

	@BeforeEach
	void setUp() {
		owner = new Owner();
		owner.setId(1);
		owner.setFirstName("George");
		owner.setLastName("Franklin");
		owner.setAddress("110 W. Liberty St.");
		owner.setCity("Madison");
		owner.setTelephone("6085551023");
	}

	@Test
	void shouldGetAndSetFields() {
		assertThat(owner.getAddress()).isEqualTo("110 W. Liberty St.");
		assertThat(owner.getCity()).isEqualTo("Madison");
		assertThat(owner.getTelephone()).isEqualTo("6085551023");
	}

	@Test
	void shouldReturnEmptyPetListInitially() {
		assertThat(owner.getPets()).isEmpty();
	}

	@Test
	void shouldAddNewPet() {
		Pet pet = new Pet();
		pet.setName("Fido");
		owner.addPet(pet);
		assertThat(owner.getPets()).hasSize(1);
		assertThat(owner.getPets().get(0).getName()).isEqualTo("Fido");
	}

	@Test
	void shouldNotAddExistingPet() {
		Pet pet = new Pet();
		pet.setId(5);
		pet.setName("Fido");
		owner.addPet(pet);
		assertThat(owner.getPets()).isEmpty();
	}

	@Test
	void shouldFindPetByName() {
		Pet pet = new Pet();
		pet.setName("Buddy");
		owner.addPet(pet);
		assertThat(owner.getPet("Buddy")).isSameAs(pet);
		assertThat(owner.getPet("buddy")).isSameAs(pet);
	}

	@Test
	void shouldReturnNullForUnknownPetName() {
		assertThat(owner.getPet("Unknown")).isNull();
	}

	@Test
	void shouldFindPetByNameIgnoringNew() {
		Pet newPet = new Pet();
		newPet.setName("NewPet");
		owner.addPet(newPet);

		// ignoreNew=false should find it
		assertThat(owner.getPet("NewPet", false)).isSameAs(newPet);
		// ignoreNew=true should skip new (unsaved) pets
		assertThat(owner.getPet("NewPet", true)).isNull();
	}

	@Test
	void shouldFindSavedPetByNameIgnoringNew() {
		Pet savedPet = new Pet();
		savedPet.setId(10);
		savedPet.setName("Saved");
		owner.getPets().add(savedPet);

		assertThat(owner.getPet("Saved", true)).isSameAs(savedPet);
	}

	@Test
	void shouldFindPetById() {
		Pet pet = new Pet();
		pet.setId(7);
		pet.setName("Rex");
		owner.getPets().add(pet);

		assertThat(owner.getPet(7)).isSameAs(pet);
	}

	@Test
	void shouldReturnNullForUnknownPetId() {
		assertThat(owner.getPet(999)).isNull();
	}

	@Test
	void shouldSkipNewPetsWhenFindingById() {
		Pet newPet = new Pet();
		newPet.setName("NewPet");
		owner.addPet(newPet);
		assertThat(owner.getPet(Integer.valueOf(0))).isNull();
	}

	@Test
	void shouldAddVisitToPet() {
		Pet pet = new Pet();
		pet.setId(3);
		pet.setName("Max");
		owner.getPets().add(pet);

		Visit visit = new Visit();
		visit.setDescription("Checkup");

		owner.addVisit(3, visit);
		assertThat(pet.getVisits()).hasSize(1);
	}

	@Test
	void shouldThrowWhenAddVisitWithNullPetId() {
		assertThatThrownBy(() -> owner.addVisit(null, new Visit())).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void shouldThrowWhenAddVisitWithNullVisit() {
		assertThatThrownBy(() -> owner.addVisit(1, null)).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void shouldThrowWhenAddVisitWithInvalidPetId() {
		assertThatThrownBy(() -> owner.addVisit(999, new Visit())).isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void shouldProduceToString() {
		String str = owner.toString();
		assertThat(str).contains("George");
		assertThat(str).contains("Franklin");
		assertThat(str).contains("110 W. Liberty St.");
		assertThat(str).contains("Madison");
		assertThat(str).contains("6085551023");
	}

}
