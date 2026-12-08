# 19 — Wired Packet Format Analysis

## Main idea

Inspect a packet captured on a wired Ethernet interface. The frame contains an Ethernet header, an IP packet, and usually TCP or UDP inside IP.

```text
Ethernet → IPv4 → TCP/UDP → application data
```

## Fields to find

| Layer | Fields |
|---|---|
| Ethernet II | Destination/source MAC, EtherType |
| IPv4 | Source/destination IP, TTL, protocol, total length |
| TCP | Ports, flags, sequence/ACK numbers, window |
| UDP | Ports, length, checksum |

Typical header sizes: Ethernet 14 bytes, IPv4 20 bytes minimum, TCP 20 bytes minimum, UDP 8 bytes. Options and VLAN tags add bytes. The adapter may remove Ethernet FCS before capture.

## What to do in Wireshark

1. Choose the wired interface and start capture.
2. Generate a ping and TCP/UDP traffic; stop capture.
3. Use filters `icmp`, `tcp`, and `udp`.
4. Expand the Ethernet, IPv4, and TCP/UDP sections and record their fields.
5. Compare MAC addresses (local link) with IP addresses (end-to-end host addressing).

## What to record in your manual

Write the interface and filters used. Make a table with packet number, protocol, addresses, ports, length, and what a field means. Include one TCP and one UDP packet if available.

## Remember

- EtherType identifies what Ethernet carries.
- IPv4 protocol 6 is TCP; protocol 17 is UDP.
- TCP SYN begins connection setup; UDP has no handshake.
- Captures may omit FCS and may not show encrypted data.
