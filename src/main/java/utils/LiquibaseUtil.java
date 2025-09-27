package utils;

import liquibase.command.CommandScope;
import liquibase.command.core.UpdateCommandStep;
import liquibase.command.core.helpers.DbUrlConnectionCommandStep;
import liquibase.database.Database;
import liquibase.database.DatabaseFactory;
import liquibase.exception.LiquibaseException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class LiquibaseUtil {

    private static final String URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";

    public static void startLiquibase() throws LiquibaseException {
        try {
            Connection connection = DriverManager.getConnection(URL);
            Database database = DatabaseFactory.getInstance().findCorrectDatabaseImplementation(new liquibase.database.jvm.JdbcConnection(connection));

            CommandScope updateCommand = new CommandScope(UpdateCommandStep.COMMAND_NAME);
            updateCommand.addArgumentValue(DbUrlConnectionCommandStep.DATABASE_ARG, database);
            updateCommand.addArgumentValue(UpdateCommandStep.CHANGELOG_FILE_ARG, "db.changelog/db.changelog-master.yaml");
            updateCommand.execute();
        } catch (SQLException | LiquibaseException e) {
            throw new LiquibaseException(e);
        }
    }
}
