package home.dangbei.shutdown;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;
import java.io.DataOutputStream;

public class ShutdownActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        boolean ok = false;
        try {
            Process p = Runtime.getRuntime().exec("su");
            DataOutputStream dos = new DataOutputStream(p.getOutputStream());
            dos.writeBytes("reboot -p\n");
            dos.writeBytes("exit\n");
            dos.flush();
            int code = p.waitFor();
            ok = (code == 0);
        } catch (Throwable t) {
            ok = false;
        }
        // 若能执行到这里说明关机失败（成功的话系统已断电）
        Toast.makeText(this, ok ? "正在关机..." : "关机失败，请授权 root", Toast.LENGTH_LONG).show();
        finish();
    }
}
