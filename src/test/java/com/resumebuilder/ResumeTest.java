package com.resumebuilder;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.resumebuilder.entity.Education;
import com.resumebuilder.entity.Experience;
import com.resumebuilder.entity.Resume;
import com.resumebuilder.util.TextUtils;

class ResumeTest {

	@Test
	void periodHandlesEmptyValues() {
		assertEquals("", TextUtils.period(null, null));
		assertEquals("2020", TextUtils.period("2020", ""));
		assertEquals("2020 \u2013 2024", TextUtils.period("2020", "2024"));
	}

	@Test
	void completenessGrowsWithContent() {
		Resume r = new Resume();
		assertEquals(0, r.getCompleteness());
		r.setFullName("Jane Doe");
		r.addEducation(new Education());
		r.addExperience(new Experience());
		assertEquals(45, r.getCompleteness());
	}
}
