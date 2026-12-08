# 09 — Single-Area OSPFv2

## Main idea

OSPFv2 is a dynamic routing protocol for IPv4. Routers exchange link-state information, build a map of the network, and use Dijkstra's shortest-path algorithm to choose routes. In this practical, all routers belong to Area 0.

## Topology and addresses

Three 2911 routers connect in a triangle. Each router also connects to a switch and one PC. Use the assigned Packet Tracer file if its addressing/interface plan differs from this example.

| Connection | First address | Second address | Subnet |
|---|---|---|---|
| R0–R1 serial | R0 S0/0/0 `10.0.0.1` | R1 S0/0/0 `10.0.0.2` | `10.0.0.0/30` |
| R0–R2 serial | R0 S0/0/1 `10.0.0.5` | R2 S0/0/0 `10.0.0.6` | `10.0.0.4/30` |
| R1–R2 serial | R1 S0/0/1 `10.0.0.9` | R2 S0/0/1 `10.0.0.10` | `10.0.0.8/30` |
| R0 LAN / PC0 | `192.168.1.1` / `192.168.1.2` | Gateway `192.168.1.1` | `/24` |
| R1 LAN / PC1 | `192.168.2.1` / `192.168.2.2` | Gateway `192.168.2.1` | `/24` |
| R2 LAN / PC2 | `192.168.3.1` / `192.168.3.2` | Gateway `192.168.3.1` | `/24` |

`/30` mask is `255.255.255.252`; it provides two usable addresses for a router-to-router link.

## Key terms

- Router ID uniquely identifies a router: example R0 `1.1.1.1`, R1 `2.2.2.2`, R2 `3.3.3.3`.
- OSPF process ID (here `10`) is local to the router; it does not need to match on neighbors.
- Wildcard mask is the inverse of the subnet mask: `/24` → `0.0.0.255`; `/30` → `0.0.0.3`.
- Lower total OSPF cost is preferred. Cost is commonly based on interface bandwidth.

## What to do in Packet Tracer

1. Open the assigned [OSPF activity](Configuring%20OSPFv2%20in%20a%20Single%20Area.pka) or [ospf.pkt](ospf.pkt); this folder contains both. Check which one your lab uses.
2. Check actual serial-interface names. A 2911 may need a serial module. Set `clock rate 64000` on a DCE interface only, if required.
3. Assign PC IPs/masks/gateways. Configure and enable the router's LAN and serial interfaces.
4. Add OSPF process 10, a unique router ID, and network statements for each directly connected network in area 0.

### OSPF configuration

**Router0**

```text
router ospf 10
router-id 1.1.1.1
network 192.168.1.0 0.0.0.255 area 0
network 10.0.0.0 0.0.0.3 area 0
network 10.0.0.4 0.0.0.3 area 0
```

**Router1**

```text
router ospf 10
router-id 2.2.2.2
network 192.168.2.0 0.0.0.255 area 0
network 10.0.0.0 0.0.0.3 area 0
network 10.0.0.8 0.0.0.3 area 0
```

**Router2**

```text
router ospf 10
router-id 3.3.3.3
network 192.168.3.0 0.0.0.255 area 0
network 10.0.0.4 0.0.0.3 area 0
network 10.0.0.8 0.0.0.3 area 0
```

Enter each block in global configuration mode after interface setup. Change interface names and IPs if your file differs.

## Verify and record

```text
show ip interface brief
show ip ospf neighbor
show ip route
show ip protocols
```

Interfaces should be `up/up`; each router should show two OSPF neighbors in `FULL` state; remote LAN routes should have an `O` code. From PC0, ping `192.168.2.2` and `192.168.3.2`.

For your manual, draw the triangle, record interface addresses/router IDs, show neighbor and route output, and include the cross-LAN ping result. Explain that remote routes were learned dynamically, not entered as static routes.

## Remember

- OSPF is link-state; RIP is distance-vector.
- Area 0 is the backbone area.
- Neighbors need compatible links/subnets and the same area.
- Check DCE clocking, `no shutdown`, unique router IDs, and wildcard masks if neighbors do not form.
