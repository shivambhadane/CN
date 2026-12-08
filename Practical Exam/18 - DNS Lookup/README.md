# 18 — DNS Lookup

## Main idea

DNS translates host names to IP addresses. An A record gives IPv4; an AAAA record gives IPv6. Reverse DNS uses a PTR record to look up a host name from an IP, when one exists.

```text
name ── A/AAAA ──> IP address
IP address ── PTR ──> host name (may not exist)
```

A hostname is not a full URL. Reverse DNS may return no name or a canonical hostname, not a web address.

## What to do manually

Try:

```text
nslookup example.com
nslookup 8.8.8.8
```

Then run [DnsLookup.java](DnsLookup.java):

```bash
javac DnsLookup.java
java DnsLookup
```

Choose 1 for hostname-to-IP or 2 for IP-to-hostname. The program uses Java `InetAddress.getByName()`.

## What to record in your manual

Record the query, choice, answer, and whether it worked. Explain that reverse lookup needs a PTR record and may fail when no PTR is configured.

## Remember

- DNS lookup is different from connecting to a server.
- DNS may return multiple IPs, and answers can be cached.
- A URL includes more than a hostname, such as scheme and path.
