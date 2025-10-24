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
@Command(group = "CreateCommands") // Optional: group commands for better organization
public class CreateCommands {

	private Logger logger = LoggerFactory.getLogger(this.getClass());	
	private final CreateService createService;
	
	public CreateCommands(CreateService createService) {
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
    
    @Command(command = "createExecute", description = "Create Something for database")
    public String createCommand(String createSQL) {
    	String result = createService.createExecute(createSQL);
    	return result;
    }
    
    @Command(command = "insert" , description = "Insert Data to Specific Table")
    public String insertTable(
    		@Option(longNames = "table", shortNames = 't', required = true, description = "target Table Name") String tableName,
    		@Option(longNames = "columns", shortNames= 'c', required = true, description = "target Columns Name, seperate comma") String columns,
    		@Option(longNames = "datas", shortNames = 'd', required = true, description = "insert Data line, seperate comma") String data
    		) {
    		
    	String result = createService.insertData(tableName, columns, data);
		return result;
    }
    
}