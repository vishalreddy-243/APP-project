package medicinereminder;

class LoginService {
	private static final String DEFAULT_USER = "user";
	private static final String DEFAULT_PASS = "pass";

	public boolean authenticate(String username, String password) {
		return DEFAULT_USER.equals(username) && DEFAULT_PASS.equals(password);
	}
}


