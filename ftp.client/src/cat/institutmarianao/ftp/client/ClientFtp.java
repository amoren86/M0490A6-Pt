package cat.institutmarianao.ftp.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Simple sequential FTP client. Designed for academic purposes.
 */
public class ClientFtp {

	// FTP COMMANDS
	public static final String CMD_USER = "USER ";
	public static final String CMD_PASS = "PASS ";
	public static final String CMD_PASV = "PASV";
	public static final String CMD_LIST = "LIST";
	public static final String CMD_RETR = "RETR ";
	public static final String CMD_CWD = "CWD ";
	public static final String CMD_CDUP = "CDUP";
	public static final String CMD_PWD = "PWD";
	public static final String CMD_QUIT = "QUIT";

	// DEFAULTS
	public static final int DEFAULT_PORT = 21;
	public static final int BUFFER_SIZE = 4096;
	public static final String CONSOLE_PROMPT = "ftp> ";

	private Socket controlSocket; // Socket for control connection
	private BufferedReader controlReader; // Reader for reading responses from the control connection
	private PrintWriter controlWriter; // Writer for sending commands to the control connection

	/**
	 * Connects to the FTP server on the default port (21) and initializes control
	 * streams.
	 *
	 * @param server FTP server hostname or IP address
	 * @throws IOException if an I/O error occurs when connecting or initializing
	 *                     streams
	 */
	public void connect(String server) throws IOException {
		connect(server, DEFAULT_PORT);
	}

	/**
	 * Connects to the FTP server and initializes control streams.
	 *
	 * @param server FTP server hostname or IP address
	 * @param port   FTP server port (default is 21)
	 * @throws IOException if an I/O error occurs when connecting or initializing
	 *                     streams
	 */
	public void connect(String server, int port) throws IOException {
		// TODO set controlSocket to connect to the server and port
		// TODO initialize controlReader to read from the controlSocket's input stream
		// TODO controlWriter to write to the controlSocket's output stream, with
		// auto-flush enabled

		// TODO Read response 220
	}

	/**
	 * Authenticates with the FTP server using the provided username and password.
	 *
	 * @param user FTP username
	 * @param pass FTP password
	 * @throws IOException if an I/O error occurs when sending the command or
	 *                     reading the response
	 */
	public void authenticate(String user, String pass) throws IOException {
		// TODO Send USER command
		// TODO Send PASS command
	}

	/**
	 * Changes the current working directory on the FTP server to the specified
	 *
	 * @param directory the target directory to change to
	 * @throws IOException if an I/O error occurs when sending the command or
	 *                     reading the response
	 */
	public void cwd(String directory) throws IOException {
		// TODO Send CWD command with the specified directory
	}

	/**
	 * Changes the current working directory on the FTP server to the parent
	 * directory.
	 *
	 * @throws IOException if an I/O error occurs when sending the command or
	 *                     reading the response
	 */
	public void cdup() throws IOException {
		// TODO Send CDUP command
	}

	/**
	 * Retrieves and prints the current working directory on the FTP server.
	 *
	 * @throws IOException if an I/O error occurs when sending the command or
	 *                     reading the response
	 */
	public void pwd() throws IOException {
		// TODO Send PWD command
	}

	/**
	 * Lists the contents of the current directory on the FTP server and writes the
	 *
	 * @param out the OutputStream to write the directory listing to
	 * @throws IOException if an I/O error occurs during the listing process
	 */
	public void list(OutputStream out) throws IOException {
		// TODO Enter passive mode to establish a data connection
		// TODO Send LIST command
		// TODO Transfer data from the data connection to the provided OutputStream
	}

	/**
	 * Retrieves the specified file from the FTP server and writes its contents to
	 * the
	 *
	 * @param filename the name of the file to retrieve from the FTP server
	 * @param out      the OutputStream to write the file contents to
	 * @throws IOException if an I/O error occurs during the file retrieval process
	 */
	public void retr(String filename, OutputStream out) throws IOException {
		// TODO Enter passive mode to establish a data connection
		// TODO Send RETR command with the specified filename
		// TODO Transfer data from the data connection to the provided OutputStream
	}

	/**
	 * Sends the QUIT command to the FTP server and closes the control connection.
	 *
	 * @throws IOException if an I/O error occurs when sending the command or
	 *                     closing the connection
	 */
	public void quit() throws IOException {
		// TODO Send QUIT command
		// TODO Close the control socket and associated streams
	}

	// Send PASV command and parse the response to establish a data connection
	private Socket enterPassiveMode() throws IOException {
		// TODO Send PASV command and read response
		// TODO Check if response starts with 227, if not throw an IOException
		// indicating failure to enter passive mode
		// TODO Parse response to extract host and port for data connection
		// TODO Create and return a new Socket connected to the extracted host and port
		// TODO Return the created Socket for the data connection

		return null;
	}

	// Reads data from the data socket and writes it to the provided OutputStream,
	// then closes the data socket and reads the final response from the control
	// connection
	private void transferData(Socket dataSocket, OutputStream out) throws IOException {
		// TODO Transfer data from the data socket to the provided OutputStream
		// TODO Close the data socket
		// TODO Read response
	}

	// Sends a command to the FTP server and reads the response, printing the
	// command and response to the console for debugging purposes
	private String sendCommand(String command) throws IOException {
		// TODO Write the command to the control connection using controlWriter
		// TODO Print the command to the console prefixed with CONSOLE_PROMPT for
		// debugging purposes
		// TODO Read and return the response from the control connection using
		// readResponse()
		return null;
	}

	// Reads lines from the control connection until it encounters a line that
	// indicates the end of a multi-line response (i.e., a line where the fourth
	// character is a space), printing each line to the console for debugging
	// purposes
	private String readResponse() throws IOException {
		// TODO Read lines from the control connection using controlReader until a line
		// is encountered where the fourth character is a space, indicating the end of a
		// multi-line response
		// TODO Print each line read from the control connection to the console for
		// debugging purposes
		// TODO Return the last line read from the control connection, which contains
		// the final response code and message
		return null;
	}
}
