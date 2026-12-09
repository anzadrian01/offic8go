package app.offic8.luci;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "LuciDeviceProfile")
public class LuciDeviceProfilePlugin extends Plugin {
  @PluginMethod
  public void getProfile(PluginCall call) {
    JSObject out = new JSObject();
    ActivityManager am = (ActivityManager) getContext().getSystemService(Context.ACTIVITY_SERVICE);
    ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
    if (am != null) am.getMemoryInfo(mi);
    out.put("totalRamMb", mi.totalMem / (1024L * 1024L));
    out.put("availableRamMb", mi.availMem / (1024L * 1024L));
    out.put("lowRamDevice", am != null && am.isLowRamDevice());
    out.put("hardware", Build.HARDWARE == null ? "" : Build.HARDWARE);
    out.put("manufacturer", Build.MANUFACTURER == null ? "" : Build.MANUFACTURER);
    out.put("device", Build.DEVICE == null ? "" : Build.DEVICE);
    out.put("model", Build.MODEL == null ? "" : Build.MODEL);
    if (Build.VERSION.SDK_INT >= 31) out.put("socModel", Build.SOC_MODEL == null ? "" : Build.SOC_MODEL);
    else out.put("socModel", "");
    out.put("androidVersion", Build.VERSION.RELEASE);
    StatFs stat = new StatFs(getContext().getFilesDir().getAbsolutePath());
    out.put("availableStorageMb", (stat.getAvailableBytes() / (1024L * 1024L)));
    call.resolve(out);
  }
}
