package utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class IPAddressFetcher {

    public static void main(String[] args) {
        String ip = getPublicIPAddress();
        if (ip != null) {
            System.out.println("Your public IP address is: " + ip);
        } else {
            System.out.println("Unable to retrieve public IP address.");
        }
    }

    public static String getPublicIPAddress() {
        String[] services = {
                "https://ifconfig.me",
                "https://ipinfo.io/ip",
                "https://api64.ipify.org"
        };

        for (String service : services) {
            try {
                URL url = new URL(service);
                BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));
                String ipAddress = br.readLine();
                br.close();
                return ipAddress;  // Return the first successful IP
            } catch (Exception e) {
                System.out.println("Could not retrieve IP from: " + service);
            }
        }
        return null;
    }
}

