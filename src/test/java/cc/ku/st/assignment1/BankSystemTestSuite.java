package cc.ku.st.assignment1;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

/**
 * Runs all bank system tests in one run.
 * You can run this suite from IntelliJ or via Maven (mvn test).
 */
@Suite
@SelectClasses({
        BankAccountTest.class,
        BankTest.class,
        BankAccountParameterizedTest.class,
        BankTransferParameterizedTest.class
})
public class BankSystemTestSuite {
}
