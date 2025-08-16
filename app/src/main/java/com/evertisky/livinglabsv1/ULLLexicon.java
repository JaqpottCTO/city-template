package com.evertisky.livinglabsv1;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ULLLexicon {
    private static final Logger LOGGER = Logger.getLogger(ULLLexicon.class.getName());
    private static final DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference("ULLLexicon");
    public static final Map<String, Map<String, Object>> lexicon = new HashMap<>();

    static {
        try {
            // Initial lexicon setup with room for additional attributes
            addLexiconEntry("CityKernel", "CK001", "The core functional unit for city-specific UAM operations, integrating city and sector IDs.", new String[]{"High", "Critical", "Mandatory"});
            addLexiconEntry("Vertiport", "VP001", "Designated areas for eVTOLs to take off, land, and charge, with specific types for various stakeholder uses.", new String[]{"Variable", "Regulated", "High"});
            addLexiconEntry("StakeholderType", "ST001", "Classification of UAM ecosystem participants, including operators, managers, and regulatory bodies.", new String[]{"Varies", "High", "Defined"});
            addLexiconEntry("WorkforceData", "WD001", "Information related to workforce assessment, including roles, skills, and projections for UAM operational needs.", new String[]{"Identifiable", "Evolving", "Growing"});
            // Adding new categories as per requirements
            addLexiconEntry("CPG", "CPG001", "Consumer Packaged Goods operations involve the delivery of retail goods directly to consumers or retail outlets using UAM technologies.", new String[]{"High Demand", "Efficient", "Scalable"});
            addLexiconEntry("Public Safety", "PS001", "UAM operations dedicated to enhancing community safety, including emergency response, surveillance, and disaster relief efforts.", new String[]{"Critical", "Regulated", "High Impact"});
            addLexiconEntry("Cargo (RAM)", "CR001", "Regional Air Mobility cargo operations focus on the transport of goods over short to medium distances, optimizing supply chain efficiency.", new String[]{"Flexible", "High Capacity", "Cost Effective"});
            addLexiconEntry("Passenger", "PSG001", "UAM passenger services provide aerial transportation for individuals or groups, offering an alternative to traditional ground-based transit.", new String[]{"High Volume", "Safe", "Convenient"});
            addLexiconEntry("Retail Delivery", "RD001", "UAM-enabled delivery services catering to the retail sector, providing rapid transport of goods from distribution centers to consumers or retail locations.", new String[]{"Timely", "Reliable", "Eco-Friendly"});

            // Push lexicon to Firebase
            pushLexiconToFirebase();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error initializing ULLLexicon", e);
        }
    }

    private static void addLexiconEntry(String key, String spsfLabel, String description, String[] attributes) {
        lexicon.put(key, Map.of(
                "SPSFLabel", spsfLabel,
                "Description", description,
                "Attributes", Map.of(
                        "Attribute1", attributes.length > 0 ? attributes[0] : "",
                        "Attribute2", attributes.length > 1 ? attributes[1] : "",
                        "Attribute3", attributes.length > 2 ? attributes[2] : ""
                )
        ));
    }

    private static void pushLexiconToFirebase() {
        mDatabase.setValue(lexicon)
                .addOnSuccessListener(aVoid -> LOGGER.info("Lexicon successfully pushed to Firebase."))
                .addOnFailureListener(e -> LOGGER.log(Level.SEVERE, "Failed to push lexicon to Firebase.", e));
    }

    // Provides a method to access the lexicon from other parts of the app
    public static Map<String, Map<String, Object>> getLexicon() {
        return lexicon;
    }
}
