package com.sifasPage.tools;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

public class EtcHelper {
	public static File[] GetFiles(final String path, final String searchPattern) {
	    final Pattern re = Pattern.compile(searchPattern.replace("*", ".*").replace("?", ".?"));
	    return new File(path).listFiles(new FilenameFilter() {
	        @Override
	        public boolean accept(File dir, String name) {
	            return new File(dir, name).isFile() && re.matcher(name).matches();
	        }
	    });
	}
}
