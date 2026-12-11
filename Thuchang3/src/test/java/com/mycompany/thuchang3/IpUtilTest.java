package com.mycompany.thuchang3;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class IpUtilTest {

    @Test
    void ipv4() {
        assertTrue(IpUtil.isIpv4("0.0.0.0"));
        assertTrue(IpUtil.isIpv4("255.255.255.255"));
        assertTrue(IpUtil.isIpv4("192.168.1.1"));
        assertFalse(IpUtil.isIpv4("256.1.1.1"));
        assertFalse(IpUtil.isIpv4("1.2.3"));
        assertFalse(IpUtil.isIpv4("google.com"));
    }

    @Test
    void ipv6() {
        assertTrue(IpUtil.isIpv6("::1"));
        assertTrue(IpUtil.isIpv6("::"));
        assertTrue(IpUtil.isIpv6("2001:db8::1"));
        assertTrue(IpUtil.isIpv6("fe80::1"));
        assertTrue(IpUtil.isIpv6("1:2:3:4:5:6:7:8"));
        assertTrue(IpUtil.isIpv6("::ffff:192.168.1.1"));
        assertTrue(IpUtil.isIpv6("fe80::1%12"));
        assertFalse(IpUtil.isIpv6("fe80::1%"));
        assertFalse(IpUtil.isIpv6("fe80::1%bad host"));
        assertFalse(IpUtil.isIpv6("1:2:3:4:5:6:7"));
        assertFalse(IpUtil.isIpv6("1::2::3"));
        assertFalse(IpUtil.isIpv6("abc:def"));
        assertFalse(IpUtil.isIpv6("http://google.com"));
    }

    @Test
    void isIp() {
        assertTrue(IpUtil.isIp("8.8.8.8"));
        assertTrue(IpUtil.isIp("fd00::1"));
        assertFalse(IpUtil.isIp(""));
        assertFalse(IpUtil.isIp("google.com"));
    }
}
