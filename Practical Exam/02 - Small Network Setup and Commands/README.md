# 02 — Small Network Setup and Commands

## Main idea

A switch joins wired devices in one LAN. An access point joins Wi-Fi devices to that LAN. A router connects different IP networks. Every host needs a unique IP address, the correct subnet mask, and a gateway when it needs to reach another network.

## Example Packet Tracer setup

Use a server, 2911 router, 2960 switch, access point, two PCs, and two laptops.

```text
Server ─ Router ─ Switch ─ PCs
                    └─ Access Point ))) laptops
```

The server is on a separate router interface/subnet. The PCs and wireless laptops share the LAN behind the switch/AP.

| Device                       | IP           | Mask          | Gateway     |
| ---------------------------- | ------------ | ------------- | ----------- |
| Router LAN                   | 192.168.1.1  | 255.255.255.0 | —           |
| PC-A                         | 192.168.1.10 | 255.255.255.0 | 192.168.1.1 |
| PC-B                         | 192.168.1.11 | 255.255.255.0 | 192.168.1.1 |
| Laptop-A                     | 192.168.1.12 | 255.255.255.0 | 192.168.1.1 |
| Laptop-B                     | 192.168.1.13 | 255.255.255.0 | 192.168.1.1 |
| Router server-side interface | 192.168.2.1  | 255.255.255.0 | —           |
| Server                       | 192.168.2.2  | 255.255.255.0 | 192.168.2.1 |

## What to do in Packet Tracer

1. Place the devices and connect server→router, router→switch, PCs→switch, and switch→AP with straight-through links.
2. Give the router interfaces `192.168.1.1/24` and `192.168.2.1/24`; enable them with `no shutdown`.
3. Enter the IP, mask, and gateway on every PC, laptop, and server.
4. Set an SSID on the AP, for example `CN-Lab`; join both laptops to it. If security is required, use the same Wi-Fi password on the AP and laptops.
5. Ping a same-LAN PC, then the gateway, then the server. Try a ping again if the first one times out while ARP is learned.

## Commands to know

| Command | Use |
|---|---|
| `ping <IP>` | Test reachability with ICMP. |
| `ipconfig /all` | Show Windows IP, mask, gateway, DNS, and adapter details. |
| `ifconfig` / `ip addr` | Show Linux/Unix interface information. |
| `arp -a` | Show cached IP-to-MAC mappings. |
| `netstat -an` / `ss -tuna` | Show connections and listening ports. |
| `nbtstat -n` | Show local NetBIOS names in Windows. |
| `nslookup <name>` | Ask DNS for an address or reverse name. |
| `route print` / `ip route` | Show the routing table. |
| `tracert` / `traceroute` | Show the hops to a destination. |
| `pathping` | Windows route and per-hop loss check. |
| `nmap <lab-host>` | Discover hosts/services in an authorized lab. |

Packet Tracer supports only some operating-system commands. Try its PC Command Prompt for `ipconfig`, `ping`, `arp`, and `tracert`; use Windows or Ubuntu for commands it lacks, especially `nmap`, `pathping`, and `nbtstat`.

## What to record in your manual

Draw the topology and label ports. Copy the address table and SSID. Record the commands you ran and what each result means: IP setup, local reachability, gateway reachability, routing, ARP, or DNS. Note which commands had to be run outside Packet Tracer.

## Key points

- Network address = `IP AND subnet mask`.
- Hosts in the same subnet can communicate through a switch.
- A host uses its default gateway to reach another subnet.
- A failed ping can be caused by a firewall; it does not always mean the device is off.
