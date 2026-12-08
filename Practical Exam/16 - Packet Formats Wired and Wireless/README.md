# 16 — Packet Formats on Wired and Wireless Networks

## Main idea

Network data is wrapped in layers. Wireshark shows the link-layer frame, the IP packet inside it, then the TCP segment or UDP datagram and application data.

```text
Wired:    Ethernet → IP → TCP or UDP → application data
Wireless: 802.11 → IP → TCP or UDP → application data
```

Wireless captures may also include radiotap information. A wireless payload may be encrypted, so its contents may not be readable.

## Fields to recognize

| Layer | Important fields |
|---|---|
| Ethernet II | Source MAC, destination MAC, EtherType |
| 802.11 | Frame type, transmitter/receiver/BSSID addresses |
| IPv4 | Source/destination IP, TTL, protocol, total length |
| TCP | Source/destination ports, sequence/ACK numbers, flags, window |
| UDP | Source/destination ports, length, checksum |

Common minimum header sizes: Ethernet II 14 bytes (no VLAN), IPv4 20 bytes, TCP 20 bytes, UDP 8 bytes. Options can make headers longer. The adapter may remove Ethernet FCS before Wireshark captures the frame.

## What to do manually

1. Capture on the wired interface. Generate a ping and TCP or UDP traffic.
2. Stop capture, select a packet, and expand its link, IP, and transport layers.
3. Repeat on a wireless interface if available.
4. Try filters: `arp`, `icmp`, `tcp`, `udp`. For a port, use `tcp.port == 5000` or `udp.port == 5003`.
5. Compare the wired Ethernet header with the wireless 802.11 header.

Wireshark is the best fit for raw link and network headers. Fiddler mainly inspects HTTP/application traffic.

## What to write in your manual

Record interface, filter, packet number, source/destination MAC and IP, protocol, ports, and packet length. Explain that MAC addresses deliver frames on a local link, while IP addresses identify hosts across networks.

## Remember

- Ethernet EtherType and IPv4 protocol identify the next layer.
- IPv4 protocol number 6 means TCP; 17 means UDP.
- TCP SYN starts connection setup; UDP has no handshake.
- A capture shows traffic at one interface and may omit FCS or encrypted payload data.
