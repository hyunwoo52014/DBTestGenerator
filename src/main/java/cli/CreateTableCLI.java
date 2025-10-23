package cli;


import org.slf4j.LoggerFactory;
import org.springframework.shell.command.annotation.Command;
import org.springframework.shell.command.annotation.Option;

import ch.qos.logback.classic.Logger;

@Command(group = "My Commands") // Optional: group commands for better organization
public class CreateTableCLI {

	private Logger logger = (Logger) LoggerFactory.getLogger(this.getClass());
	
    @Command(command = "hello", description = "Says hello to the user.")
    public String hello(@Option(longNames = "name", shortNames = 'n', description = "The name to greet.") String name) {
        if (name != null && !name.isEmpty()) {
            return "Hello, " + name + "!";
        } else {
            return "Hello there!";
        }
    }

    @Command(command = "add", description = "Adds two numbers.")
    public int add(@Option(longNames = "num1", description = "First number.") int num1,
                   @Option(longNames = "num2", description = "Second number.") int num2) {
        return num1 + num2;
    }
}