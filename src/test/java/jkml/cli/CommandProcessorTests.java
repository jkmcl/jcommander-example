package jkml.cli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class CommandProcessorTests {

	private static final Logger logger = LoggerFactory.getLogger(CommandProcessorTests.class);

	@TempDir
	static Path tempDir;

	@BeforeEach
	void beforeEach(TestInfo testInfo) {
		logger.info("# Start of test: {}", testInfo.getDisplayName());
	}

	@Test
	void run_noArg() {
		assertEquals(CommandProcessor.SUCCESS, new CommandProcessor().run());
	}

	@Test
	void run_help() {
		assertEquals(CommandProcessor.SUCCESS, new CommandProcessor().run("-h"));
	}

	static Stream<Arguments> invalidArgsProvider() {
		return Stream.of(
				Arguments.of((Object) new String[] { "" }),
				Arguments.of((Object) new String[] { " " }),
				Arguments.of((Object) new String[] { "invalid-command" }),
				Arguments.of((Object) new String[] { "copy" }),
				Arguments.of((Object) new String[] { "copy", "-s" }),
				Arguments.of((Object) new String[] { "copy", "-s", "a" }));
	}

	@ParameterizedTest
	@MethodSource("invalidArgsProvider")
	void run_invalidArgs(String[] args) {
		assertEquals(CommandProcessor.FAILURE, new CommandProcessor().run(args));
	}

	@Test
	void run_copy() throws IOException {
		var source = tempDir.resolve("source.txt");
		var target = tempDir.resolve("target.txt");
		Files.deleteIfExists(source);
		Files.deleteIfExists(target);
		Files.createFile(source);

		assertEquals(CommandProcessor.SUCCESS,
				new CommandProcessor().run("copy", "-s", source.toString(), "-t", target.toString()));
		assertTrue(Files.exists(source));
		assertTrue(Files.exists(target));
	}

	@Test
	void run_move() throws IOException {
		var source = tempDir.resolve("source.txt");
		var target = tempDir.resolve("target.txt");
		Files.deleteIfExists(source);
		Files.deleteIfExists(target);
		Files.createFile(source);

		assertEquals(CommandProcessor.SUCCESS,
				new CommandProcessor().run("move", "-s", source.toString(), "-t", target.toString()));
		assertTrue(Files.notExists(source));
		assertTrue(Files.exists(target));
	}

	@Test
	void run_move_exception() throws IOException {
		var source = tempDir.resolve("source.txt");
		var target = tempDir.resolve("target.txt");
		Files.deleteIfExists(source);
		Files.deleteIfExists(target);

		assertEquals(CommandProcessor.FAILURE,
				new CommandProcessor().run("move", "-s", source.toString(), "-t", target.toString()));
	}

}
