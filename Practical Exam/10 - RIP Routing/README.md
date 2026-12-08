# 10 — Dynamic Routing with RIPv2

## Main idea

RIP is a **distance-vector** routing protocol. Routers share the networks they know and the hop count to reach them. The route with the fewest hops is chosen. RIPv2 carries subnet masks, so it supports classless networks and VLSM.

RIP uses UDP port 520 and normally sends updates every 30 seconds. Hop count 16 means unreachable, so the maximum usable path is 15 hops. Split horizon and route poisoning help reduce routing loops.

## Topology and proposed addresses

Use three 2911 routers in a triangle, each connected to a switch and PC. Check your assigned Packet Tracer file for different ports or addresses.

| Link | Interface addresses | Subnet |
|---|---|---|
| R0–R1 | R0 S0/0/0 `10.0.0.1`, R1 S0/0/0 `10.0.0.2` | `10.0.0.0/30` |
| R0–R2 | R0 S0/0/1 `10.0.0.5`, R2 S0/0/0 `10.0.0.6` | `10.0.0.4/30` |
| R1–R2 | R1 S0/0/1 `10.0.0.9`, R2 S0/0/1 `10.0.0.10` | `10.0.0.8/30` |
| R0 LAN / PC0 | `192.168.1.1` / `192.168.1.2`, gateway `.1` | `/24` |
| R1 LAN / PC1 | `192.168.2.1` / `192.168.2.2`, gateway `.1` | `/24` |
| R2 LAN / PC2 | `192.168.3.1` / `192.168.3.2`, gateway `.1` | `/24` |

## What to do in Packet Tracer

1. Open the assigned RIP topology or build the triangle with three routers, three switches, and three PCs.
2. Check actual interface names and DCE ends. A 2911 may need serial modules; set `clock rate 64000` only on a DCE interface if required.
3. Enter PC IPs/masks/gateways and router interface addresses. Enable router interfaces with `no shutdown`.
4. Configure RIPv2 on each router and advertise its LAN plus the 10.0.0.0 serial network.
5. Wait for updates, inspect routing tables, and ping between PCs.

### Router0

```text
enable
configure terminal
interface gigabitEthernet 0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit
interface serial 0/0/0
ip address 10.0.0.1 255.255.255.252
no shutdown
exit
interface serial 0/0/1
ip address 10.0.0.5 255.255.255.252
no shutdown
exit
router rip
version 2
no auto-summary
network 192.168.1.0
network 10.0.0.0
end
```

### Router1

```text
enable
configure terminal
interface gigabitEthernet 0/0
ip address 192.168.2.1 255.255.255.0
no shutdown
exit
interface serial 0/0/0
ip address 10.0.0.2 255.255.255.252
no shutdown
exit
interface serial 0/0/1
ip address 10.0.0.9 255.255.255.252
no shutdown
exit
router rip
version 2
no auto-summary
network 192.168.2.0
network 10.0.0.0
end
```

### Router2

```text
enable
configure terminal
interface gigabitEthernet 0/0
ip address 192.168.3.1 255.255.255.0
no shutdown
exit
interface serial 0/0/0
ip address 10.0.0.6 255.255.255.252
no shutdown
exit
interface serial 0/0/1
ip address 10.0.0.10 255.255.255.252
no shutdown
exit
router rip
version 2
no auto-summary
network 192.168.3.0
network 10.0.0.0
end
```

`network 10.0.0.0` enables RIP on the interfaces in that major network, including all three `/30` links. `no auto-summary` keeps subnet information from being summarized classfully.

## Verify and record

```text
show ip interface brief
show ip protocols
show ip route
show ip rip database
```

Remote routes should appear with `R` in `show ip route`. The RIP database command may be unavailable in some Packet Tracer IOS versions; `show ip route` is the main check. From PC0, ping `192.168.2.2` and `192.168.3.2`.

For your manual, draw the router triangle, copy the address table and RIP commands, show one `R` route, and include cross-LAN ping results. Explain that RIP learned remote LANs automatically.

## Remember

- RIPv1 is classful; RIPv2 carries masks and supports VLSM.
- RIP metric is hop count. Lowest wins; 16 means unreachable.
- RIP supports up to 15 hops; it is suited to small networks.
- RIP uses distance-vector updates; OSPF uses link-state information and cost.
- Check `version 2`, `no auto-summary`, interface status, gateways, DCE clocking, and allow time for convergence.
