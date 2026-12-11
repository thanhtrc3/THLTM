package com.mycompany.thuchang3;

/**
 * Kiểm tra cú pháp IPv4/IPv6 trên chuỗi, không tra DNS.
 */
final class IpUtil {

    private static final String IPV4_PATTERN
            = "^(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(\\.(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)){3}$";

    private IpUtil() {
    }

    static boolean isIpv4(String s) {
        return s != null && s.matches(IPV4_PATTERN);
    }

    static boolean isIpv6(String s) {
        if (s == null) {
            return false;
        }
        int pct = s.indexOf('%');
        if (pct >= 0) {
            if (pct == s.length() - 1 || !s.substring(pct + 1).matches("[0-9A-Za-z_.-]+")) {
                return false;
            }
            s = s.substring(0, pct);
        }
        if (!s.contains(":") || !s.matches("[0-9a-fA-F:.]+")) {
            return false;
        }
        String[] halves = s.split("::", -1);
        if (halves.length > 2) {
            return false;
        }
        int groups = 0;
        for (int h = 0; h < halves.length; h++) {
            if (halves[h].isEmpty()) {
                continue;
            }
            String[] parts = halves[h].split(":", -1);
            for (int i = 0; i < parts.length; i++) {
                String part = parts[i];
                boolean lastOverall = h == halves.length - 1 && i == parts.length - 1;
                if (part.indexOf('.') >= 0) {
                    if (!lastOverall || !isIpv4(part)) {
                        return false;
                    }
                    groups += 2;
                } else if (part.matches("[0-9a-fA-F]{1,4}")) {
                    groups++;
                } else {
                    return false;
                }
            }
        }
        return halves.length == 2 ? groups < 8 : groups == 8;
    }

    static boolean isIp(String s) {
        return isIpv4(s) || isIpv6(s);
    }
}
