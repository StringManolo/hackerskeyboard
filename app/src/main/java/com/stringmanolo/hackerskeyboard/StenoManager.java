package com.stringmanolo.hackerskeyboard;

import android.content.Context;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class StenoManager {
  private static final String FILE_NAME = "steno_dict.csv";
  private Map<String, String> dictionary = new HashMap<>();
  private Context context;

  public StenoManager(Context context) {
    this.context = context;
    loadDictionary();
  }

  public void loadDictionary() {
    File file = new File(context.getFilesDir(), FILE_NAME);
    if (!file.exists()) return;
    try (BufferedReader br = new BufferedReader(new FileReader(file))) {
      String line;
      while ((line = br.readLine()) != null) {
        String[] parts = line.split(",", 2);
        if (parts.length == 2) dictionary.put(parts[0], parts[1]);
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public void saveEntry(String chord, String value) {
    dictionary.put(chord, value);
    try (PrintWriter pw = new PrintWriter(new FileWriter(new File(context.getFilesDir(), FILE_NAME)))) {
      for (Map.Entry<String, String> entry : dictionary.entrySet()) {
        pw.println(entry.getKey() + "," + entry.getValue());
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public String getTranslation(String chord) {
    return dictionary.get(chord);
  }
}
