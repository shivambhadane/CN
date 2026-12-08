# 03 — Switch, Router, and Port Configuration

## Main idea

A switch connects devices inside a LAN and forwards frames using MAC addresses. A router connects IP networks and forwards packets using its routing table. Switch ports connect devices and can be assigned to VLANs.

```text
PC0, PC1 ─ Switch0 ─ Router0 ─ Switch1 ─ PC2, PC3
       LAN 1                         LAN 2
```

## Important terms

- **Access port:** carries one VLAN; normally connects a PC or printer.
- **Trunk port:** carries multiple tagged VLANs between network devices.
- **VLAN:** logical group of switch ports; each VLAN is a separate broadcast domain.
- **Default gateway:** router interface in the host's local subnet.
- **`no shutdown`:** enables a router interface.

## What to do in Packet Tracer

1. Place two switches, one router, and four PCs. Connect two PCs to each switch, and each switch to a different router interface.
2. Use separate subnets. Example: LAN 1 `192.168.1.0/24`, router `192.168.1.1`, PCs `.10` and `.11`; LAN 2 `192.168.2.0/24`, router `192.168.2.1`, PCs `.10` and `.11`.
3. Set each PC's IP, mask, and gateway. The gateway must be the router interface in that LAN.
4. Configure and enable the router interfaces:

```text
enable
configure terminal
interface gigabitEthernet 0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit
interface gigabitEthernet 0/1
ip address 192.168.2.1 255.255.255.0
no shutdown
end
```

5. Select the intended switch access ports. Example:

```text
interface fastEthernet 0/1
switchport mode access
no shutdown
```

6. Ping between PCs on the same LAN, then between PCs on different LANs. Check the router with `show ip interface brief` and `show ip route`.

## Optional VLAN port assignment

If asked to place a port in VLAN 10:

```text
vlan 10
name STUDENTS
interface fastEthernet 0/1
switchport mode access
switchport access vlan 10
show vlan brief
```

Do not configure a trunk unless the topology needs multiple VLANs on that link. A router trunk needs subinterfaces; a simple interface-per-LAN setup does not.

## What to record in your manual

Draw and label both LANs and port numbers. Make an IP/gateway table. Record the router commands, any VLAN/port commands, `show ip interface brief`, `show vlan brief` if used, and successful pings. Explain why a router is needed between different subnets.

## Remember

- Switch: Layer 2, MAC address, same LAN.
- Router: Layer 3, IP address, different networks.
- A directly connected router learns its local networks automatically; no static route is needed between those connected networks.
- Check cable/port, interface state, IP/mask, gateway, and VLAN when a ping fails.
