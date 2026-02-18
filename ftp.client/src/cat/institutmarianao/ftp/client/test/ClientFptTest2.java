package cat.institutmarianao.ftp.client.test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import cat.institutmarianao.ftp.client.ClientFtp;

public class ClientFptTest2 {

	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		ClientFtp protocol = new ClientFtp();
		try {

			protocol.connect("ftp.rediris.es", 21);

			protocol.authenticate("anonymous", "guest");
			protocol.cwd("/");
			protocol.list(System.out);
			protocol.pwd();
			protocol.cwd("debian");
			protocol.pwd();
			protocol.list(System.out);
			protocol.cwd("dists");
			protocol.pwd();
			protocol.list(System.out);
			protocol.cdup();
			protocol.pwd();
			protocol.retr("README", new FileOutputStream("README"));

			protocol.quit();
		} catch (IOException ex) {
			Logger.getLogger(ClientFptTest2.class.getName()).log(Level.SEVERE, null, ex);
		}
	}
}
