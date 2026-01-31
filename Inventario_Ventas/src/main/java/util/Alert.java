package util;

public class Alert {

	public static String showMessage(String msg) {
		String scriptText = """
					<script>
							alert('%s')
					</script>
				""";
		return String.format(scriptText, msg);
	}
	
	public static String sweetAlertMessage(String title, String text, String icon) {
		String scriptText = """
					<script>
						Swal.fire({
							  title: '%s',
							  text: '%s',
							  icon: '%s'
							});
					</script>
				""";
		return String.format(scriptText, title, text, icon);
	}
	
	public static String sweetAlertSuccess(String text) {
		return sweetAlertMessage("Exitoso", text, "success");
	}
	
	public static String sweetAlertError(String text) {
		return sweetAlertMessage("Error", text, "error");
	}
	
	public static String sweetAlertWarning(String text) {
		return sweetAlertMessage("Advertencia", text, "warning");
	}
	
	public static String sweetAlertToast(String title, String icon, int timer) {
		String scriptText = """
				<script>
				    const Toast = Swal.mixin({
				        toast: true,
				        position: 'top-end',
				        showConfirmButton: false,
				        timer: %d,
				        timerProgressBar: true,
				        didOpen: (toast) => {
				            toast.onmouseenter = Swal.stopTimer;
				            toast.onmouseleave = Swal.resumeTimer;
				        }
				    });
				    Toast.fire({
				        icon: '%s',
				        title: '%s'
				    });
				</script>
				""";

		return String.format(scriptText, timer, icon, title);
	}
}
