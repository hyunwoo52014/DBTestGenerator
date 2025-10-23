package cli;


import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.shell.command.annotation.Command;
import org.springframework.shell.command.annotation.Option;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.stereotype.Component;

import model.TableColumn;
import service.CreateService;

@ShellComponent
@Command(group = "My Commands") // Optional: group commands for better organization
public class CreateTableCLI {

	private Logger logger = LoggerFactory.getLogger(this.getClass());	
	private final CreateService createService;
	
	public CreateTableCLI(CreateService createService) {
		this.createService = createService;
	}
	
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
    
    @Command(command = "createTable", description = "create Something for database")
    public String createCommand(String tableName) {
    	String result = "Done";
    	List<TableColumn> columnList = new ArrayList<>();
    	Scanner scanner = new Scanner(System.in);
    	while(scanner.hasNext()) {
    		String inputLine = scanner.nextLine();
    		String[] abc = inputLine.split(" ");
    		if(abc[0].equalsIgnoreCase("exit")) {
    			break;
    		}
    		logger.info("inputLine : " + inputLine);
    		columnList.add(new TableColumn(abc[0], abc[1], abc[2]));

    	}
    	
    	int resultCode = createService.createTable(tableName, columnList);
    	
    	if(resultCode < 0) {
    		return "ERROR";
    	}
    	
    	return result;
    }
}