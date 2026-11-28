package com.resumebuilder.util;

public final class TextUtils {

	private TextUtils() {
	}

	public static boolean hasText(String s) {
		return s != null && !s.isBlank();
	}

	/** Builds "Jan 2022 - Present" style strings, tolerating empty values. */
	public static String period(String start, String end) {
		String s = hasText(start) ? start.trim() : "";
		String e = hasText(end) ? end.trim() : "";
		if (s.isEmpty() && e.isEmpty()) return "";
		if (e.isEmpty()) return s;
		if (s.isEmpty()) return e;
		return s + " \u2013 " + e;
	}
}
