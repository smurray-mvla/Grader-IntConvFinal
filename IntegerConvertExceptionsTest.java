import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

// TODO: Auto-generated Javadoc
/**
 * The Class IntegerConvertPart1Test.
 */
@TestMethodOrder(OrderAnnotation.class)
class IntegerConvertExceptionsTest {

    static boolean validBranch = true;
    static Set<String> branches = new HashSet<String>(Arrays.asList("main","exceptions","bin2hex"));
   
    private static String checkOriginalBranch(String sha) {
		BufferedReader br;
		String[] cmd = { "git", "switch", "-" };
		String output = sha;
		ProcessBuilder pb = new ProcessBuilder(cmd);
		pb.redirectErrorStream(true);
		try {
			Process proc = pb.start();
			proc.waitFor();
		} catch (Exception e) {
			System.out.println("Exception executing cmd");
		}
		
		String[] cmd2 = {"git","branch"};
		pb = new ProcessBuilder(cmd2);
		pb.redirectErrorStream(true);
		try {
			Process proc = pb.start();
			br = new BufferedReader(new InputStreamReader(proc.getInputStream()));
			proc.waitFor();
			output = extractActiveBranch(br);
			br.close();
		} catch (Exception e) {
			System.out.println("Exception executing cmd2");
		}
		
		String[] cmd3 = { "git", "checkout", sha };
		pb = new ProcessBuilder(cmd3);
		pb.redirectErrorStream(true);
		try {
			Process proc = pb.start();
			proc.waitFor();
		} catch (Exception e) {
			System.out.println("Exception executing cmd3");
		}
		return output;
   	
    }
    
	/**
	 * Extract process output.
	 *
	 * @param br the br
	 * @return the array list
	 * @throws Exception the exception
	 */
	private static String extractActiveBranch(BufferedReader br) throws Exception {
		String output;
		while ((output = br.readLine()) != null) {
			if (output.contains("*")) {
				if (output.contains("HEAD detached")) {
					output = output.replaceAll(".*at\s+(\\w+).*","$1");
				} else {
					output = output.replaceAll(".*\\s+", "");
				}
				return output;
			}
		}
		return "main";
	}

	/**
	 * Execute process.
	 *
	 * @param cmd       the cmd
	 * @param directory the directory
	 * @param timeout   the timeout
	 * @return the process results
	 */
	private static String getActiveBranch() {
		BufferedReader br;
		String[] cmd = { "git", "branch" };
		String output = "main";
		ProcessBuilder pb = new ProcessBuilder(cmd);
		pb.redirectErrorStream(true);
		try {
			Process proc = pb.start();
			br = new BufferedReader(new InputStreamReader(proc.getInputStream()));
			proc.waitFor();
			output = extractActiveBranch(br);
			br.close();
		} catch (Exception e) {
			System.out.println("Exception executing cmd");
		}
		if (!branches.contains(output)) {
			output = checkOriginalBranch(output);
		}
		return output;
	}    
    
    /**
     * Gets the operating system from the System.
     *
     * @return the operating system from the 
     */
    private static String getOperatingSystem() {
    	String os = System.getProperty("os.name");
    	return os;
    }
	
	/**
	 * Determines which OS the test is running on, as it makes a difference
	 *
	 * @throws Exception the exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		System.out.println("Running on: "+getOperatingSystem());
		String branch = getActiveBranch();
		validBranch = branches.contains(branch);
	}

	/**
	 * Tear down after class.
	 *
	 * @throws Exception the exception
	 */
	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	/**
	 * Sets the up.
	 *
	 * @throws Exception the exception
	 */
	@BeforeEach
	void setUp() throws Exception {
	}

	/**
	 * Tear down.
	 *
	 * @throws Exception the exception
	 */
	@AfterEach
	void tearDown() throws Exception {
	}


	/**
	 * Tests exceptions for parseByte.
	 */
	@Test
	@Order(1)
	void test_parseByteExceptions() {
		Assumptions.assumeTrue(validBranch);
		System.out.println("\nparseByte Exception Test:");
		System.out.print("   Testing No Data checks: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("+");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("_");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("");});
		System.out.println("PASSED");
		System.out.print("   Testing Bad Character checks: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("++");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("+-");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("--");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-+");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("+_");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-_");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("+a");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-a");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("_a");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("a");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("+1c2");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-2z3");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("_4");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("_42q");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-12@");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("57a9");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("57A9");});
		System.out.println("PASSED");
		System.out.print("   Testing Bounds: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("128");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-129");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("127g");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-128x");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("256");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("2147483647");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseByte("-2147483648");});
		System.out.println("PASSED");

	}
	
	/**
	 * Tests exceptions for parseInt.
	 */
	@Test
	@Order(2)
	void test_parseIntExceptions() {
		Assumptions.assumeTrue(validBranch);
		System.out.println("\nparseInt Exception Test:");
		System.out.print("   Testing No Data checks: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("+");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("-");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("_");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("");});
		System.out.println("PASSED");
		System.out.print("   Testing Bad Character checks: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("++");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("+-");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("--");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("-+");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("+_");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("-_");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("+a");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("-b");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("_z");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("y");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("+1c2");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("-2z3");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("_4");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("_42q");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("57a9");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("57A9");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("57@");});
		System.out.println("PASSED");
		System.out.print("   Testing Bounds: ");
		BigInteger value = new BigInteger(Long.toString(Long.MAX_VALUE));
		BigInteger value2 = value.add(value);
		BigInteger sum = value2.add(new BigInteger("2"));
		
		
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("2147483648");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("-2147483649");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("2147483637g");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("-2147383648x");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("5000000001");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("3000000001");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt("6500000020");});
		System.out.println("testing with BigInteger "+sum.toString());
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseInt(sum.toString());});
		System.out.println("PASSED");

	}
		
	/**
	 * Tests exceptions for parseBinStrToByte.
	 */
	@Test
	@Order(3)
	void test_parseBinStrToByteExceptions() {
		Assumptions.assumeTrue(validBranch);
		System.out.println("\nparseBinStrToByte Exception Test:");
		System.out.print("   Testing No Data checks: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0x");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("b");});
		System.out.println("PASSED");
		System.out.print("   Testing Bad Character checks: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b2");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b3");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("Ob10");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b127");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b9");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b8");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b7");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b6");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b5");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b4");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b101b");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b101c");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b0110z10");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b001_1_2");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b10111z");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b-10111");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b1-0111");});
		System.out.println("PASSED");
		System.out.print("   Testing Bounds: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b000000000");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b000000001");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b101011010");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b111111110");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b1111_1111_1111_1111_1111_1110_0000_0000");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToByte("0b010101010");});
		System.out.println("PASSED");

	}
	
	@Test
	@Order(4)
	/**
	 * Tests exceptions for parseBinStrToInt.
	 */
	void test_parseBinStrToIntExceptions() {
		Assumptions.assumeTrue(validBranch);
		System.out.println("\nparseBinStrToInt Exception Test:");
		System.out.print("   Testing No Data checks: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0x");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("b");});
		System.out.println("PASSED");
		System.out.print("   Testing Bad Character checks: ");
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b2");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b3");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("Ob10");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b127");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b9");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b8");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b7");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b6");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b5");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b4");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b101b");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b101c");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b0110z10");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b001_1_2");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b10111z");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b-10111");});
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt("0b1-0111");});
		System.out.println("PASSED");
		System.out.print("   Testing Bounds: ");
		String bigData = "0b0_0000_0000_0000_0000_0000_0000_0000_0000";
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt(bigData);});
		String bigData1 = "0b0_0000_0000_0000_0000_0000_0000_0000_0001";
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt(bigData1);});
		String bigData2 = "0b0_1001_1010_1011_1111_0011_0010_0101_1110";
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt(bigData2);});
		String bigData3 = "0b1_1111_1111_1111_1111_1111_1111_1111_1110";
		assertThrows(NumberFormatException.class, () -> {IntegerConvert.parseBinStrToInt(bigData3);});
		System.out.println("PASSED");

	}
	
}
