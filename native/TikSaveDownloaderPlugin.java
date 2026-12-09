package com.tiksave.app;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "TikSaveDownloader")
public class TikSaveDownloaderPlugin extends Plugin {
  @PluginMethod
  public void download(PluginCall call) {
    String raw = call.getString("url");
    if (raw == null || raw.trim().isEmpty()) {
      call.reject("A direct media URL is required."); return;
    }
    Uri uri;
    try { uri = Uri.parse(raw.trim()); }
    catch (Exception e) { call.reject("Invalid URL."); return; }
    String scheme = uri.getScheme();
    if (!("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme))) {
      call.reject("Only HTTP and HTTPS links are supported."); return;
    }
    String path = uri.getLastPathSegment();
    if (path == null || path.isEmpty()) path = "creator-video.mp4";
    path = path.replaceAll("[^A-Za-z0-9._-]", "_");
    try {
      DownloadManager.Request request = new DownloadManager.Request(uri);
      request.setTitle(path);
      request.setDescription("Downloading creator-authorized media with TikSave");
      request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
      request.setAllowedOverMetered(true);
      request.setAllowedOverRoaming(false);
      request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "TikSave/" + path);
      DownloadManager manager = (DownloadManager) getContext().getSystemService(Context.DOWNLOAD_SERVICE);
      manager.enqueue(request);
      JSObject result = new JSObject();
      result.put("message", "Download started. Find the file in Downloads/TikSave.");
      call.resolve(result);
    } catch (Exception e) {
      call.reject("Android could not start this download: " + e.getMessage());
    }
  }
}