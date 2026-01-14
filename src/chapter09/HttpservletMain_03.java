package chapter09;

public class HttpservletMain_03 {
	public static void method(HttpServlet http) {
		http.service();
	}
	
	public static void main(String[] args) {
		method(new LoginService());
		method(new FileDownloadService());
	}

}
