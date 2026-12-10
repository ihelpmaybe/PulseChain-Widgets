import Foundation

struct WatchItem: Codable, Identifiable, Equatable {
    var chainId: String
    var address: String
    var label: String
    var pairUrl: String?

    var id: String { "\(chainId.lowercased()):\(address.lowercased())" }
    var key: String { id }

    static let hex = WatchItem(
        chainId: "pulsechain",
        address: "0x2b591e99afE9f32eAA6214f7B7629768c40Eeb39",
        label: "HEX",
        pairUrl: nil
    )
    static let wpls = WatchItem(
        chainId: "pulsechain",
        address: "0xA1077a294dDE1B09bB078844df40758a5D0f9a27",
        label: "PLS",
        pairUrl: nil
    )
    static let defaults: [WatchItem] = [hex, wpls]
}

struct GlanceStrip: Codable, Identifiable {
    var label: String
    var primary: String
    var secondary: String?
    var change24h: Double?
    var pairUrl: String?
    var chainId: String?
    var address: String?

    var id: String { "\(label)-\(primary)" }
}

struct GlancePayload: Codable {
    var updatedAt: String
    var source: String
    var strips: [GlanceStrip]
    var chainName: String
    var chainStatus: String
    var blockAgeSec: Int?

    var hex: GlanceStrip? { strips.first }
    var pls: GlanceStrip? { strips.count > 1 ? strips[1] : nil }

    func chainWord() -> String {
        switch chainStatus {
        case "up": return "OK"
        case "degraded": return "Slow"
        case "down": return "Down"
        default: return "—"
        }
    }
}
