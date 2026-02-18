package cat.institutmarianao.ftp.client.test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import cat.institutmarianao.ftp.client.ClientFtp;

public class ClientFptTest1 {

	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		ClientFtp protocol = new ClientFtp();
		try {

			protocol.connect("ftp.gnu.org", 21);

			protocol.authenticate("anonymous", "guest");
			protocol.cwd("/");
			protocol.list(System.out);
			protocol.pwd();
			protocol.cwd("gnu");
			protocol.pwd();
			protocol.list(System.out);
			protocol.cwd("Licenses");
			protocol.pwd();
			protocol.list(System.out);
			protocol.cdup();
			protocol.pwd();
			protocol.retr("ProgramIndex", new FileOutputStream("ProgramIndex"));

			protocol.quit();
		} catch (IOException ex) {
			Logger.getLogger(ClientFptTest1.class.getName()).log(Level.SEVERE, null, ex);
		}
	}
}
