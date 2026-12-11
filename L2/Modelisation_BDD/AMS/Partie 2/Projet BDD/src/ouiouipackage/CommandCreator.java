package ouiouipackage;

import java.sql.SQLException;
import java.util.Scanner;

@FunctionalInterface
interface CommandCreator {
	void run(Scanner scan) throws SQLException;
}
