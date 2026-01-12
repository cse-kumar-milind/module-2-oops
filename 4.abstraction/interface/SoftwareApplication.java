abstract class SoftwareApplication implements Closeable {
	abstract public void open();
	abstract public void signUp();
	abstract public void signIn();
	abstract public void signOut();
	abstract public void close();
}