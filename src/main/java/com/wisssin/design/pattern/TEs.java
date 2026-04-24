package com.wisssin.design.pattern;

public class TEs {
	public static void main(String[] args) {
		Handler chain = new DigitCountHandler(new UnderscoreCountHandler(new LengthHandler(null)));

		String[] samples = {"a1_b2", "ab_cd", "abcd", "___", "12345"};
		for (String sample : samples) {
			int result = chain.handle(sample);
			System.out.println("Input: " + sample + " -> Result: " + result);
		}
	}

	interface Handler {
		int handle(String input);
	}

	private static class DigitCountHandler implements Handler {
		private final Handler next;

		private DigitCountHandler(Handler next) {
			this.next = next;
		}

		@Override
		public int handle(String input) {
			int digits = 0;
			for (int i = 0; i < input.length(); i++) {
				if (Character.isDigit(input.charAt(i))) {
					digits++;
				}
			}

			if (digits > 0) {
				return digits;
			}

			return next == null ? 0 : next.handle(input);
		}
	}

	private static class UnderscoreCountHandler implements Handler {
		private final Handler next;

		private UnderscoreCountHandler(Handler next) {
			this.next = next;
		}

		@Override
		public int handle(String input) {
			int underscores = 0;
			for (int i = 0; i < input.length(); i++) {
				if (input.charAt(i) == '_') {
					underscores++;
				}
			}

			if (underscores > 0) {
				return underscores;
			}

			return next == null ? 0 : next.handle(input);
		}
	}

	private static class LengthHandler implements Handler {
		private final Handler next;

		private LengthHandler(Handler next) {
			this.next = next;
		}

		@Override
		public int handle(String input) {
			int length = input.length();
			if (length > 0) {
				return length;
			}
			return next == null ? 0 : next.handle(input);
		}
	}
}
