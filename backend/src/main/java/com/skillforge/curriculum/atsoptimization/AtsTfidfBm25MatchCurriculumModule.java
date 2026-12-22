package com.skillforge.curriculum.atsoptimization;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AtsTfidfBm25MatchCurriculumModule {

    public record AtsTfidfBm25MatchScenarioSpec(
        String scenarioKey,
        String subDomainTag,
        String complexityTarget,
        String companyTrack,
        int timeBudgetMs,
        int difficultyRank,
        double masteryWeight,
        double passFloorScore,
        String diagnosticFocus
    ) {}

    public record AtsTfidfBm25MatchEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<AtsTfidfBm25MatchScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, AtsTfidfBm25MatchScenarioSpec> registryIndex = new LinkedHashMap<>();

    public AtsTfidfBm25MatchCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<AtsTfidfBm25MatchScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public AtsTfidfBm25MatchEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<AtsTfidfBm25MatchScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new AtsTfidfBm25MatchEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<AtsTfidfBm25MatchScenarioSpec> loadPhaseOneEntries() {
        List<AtsTfidfBm25MatchScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_001",
            "ngram_skill_stem_edgeboundary",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            33,
            2,
            1.15,
            96.0,
            "AtsTfidfBm25MatchEdgeBoundary_ngram_skill_stem_Probe_001"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_002",
            "jd_must_have_recall_faultrecovery",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            65,
            3,
            1.3,
            91.7,
            "AtsTfidfBm25MatchFaultRecovery_jd_must_have_recall_Probe_002"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_003",
            "acronym_expansion_shardrebalance",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            103,
            4,
            1.45,
            87.0,
            "AtsTfidfBm25MatchShardRebalance_acronym_expansion_Probe_003"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_004",
            "section_weight_boost_lockcontention",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            145,
            5,
            1.6,
            81.1,
            "AtsTfidfBm25MatchLockContention_section_weight_boost_Probe_004"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_005",
            "synonym_ontology_invariantaudit",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            215,
            1,
            1.75,
            72.4,
            "AtsTfidfBm25MatchInvariantAudit_synonym_ontology_Probe_005"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_006",
            "ngram_skill_stem_failoverdrill",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            45,
            2,
            1.9,
            91.0,
            "AtsTfidfBm25MatchFailoverDrill_ngram_skill_stem_Probe_006"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_007",
            "jd_must_have_recall_productiontrace",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            63,
            3,
            2.05,
            96.0,
            "AtsTfidfBm25MatchProductionTrace_jd_must_have_recall_Probe_007"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_008",
            "acronym_expansion_baseline",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            95,
            4,
            2.2,
            93.1,
            "AtsTfidfBm25MatchBaseline_acronym_expansion_Probe_008"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_009",
            "section_weight_boost_streamingload",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            133,
            5,
            1.0,
            88.4,
            "AtsTfidfBm25MatchStreamingLoad_section_weight_boost_Probe_009"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_010",
            "synonym_ontology_scaleout",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            175,
            1,
            1.15,
            82.5,
            "AtsTfidfBm25MatchScaleOut_synonym_ontology_Probe_010"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_011",
            "ngram_skill_stem_latencybudget",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            245,
            2,
            1.3,
            73.8,
            "AtsTfidfBm25MatchLatencyBudget_ngram_skill_stem_Probe_011"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_012",
            "jd_must_have_recall_memoryceiling",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            75,
            3,
            1.45,
            92.4,
            "AtsTfidfBm25MatchMemoryCeiling_jd_must_have_recall_Probe_012"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_013",
            "acronym_expansion_regressioncheck",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            93,
            4,
            1.6,
            89.4,
            "AtsTfidfBm25MatchRegressionCheck_acronym_expansion_Probe_013"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_014",
            "section_weight_boost_zerodowntime",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            125,
            5,
            1.75,
            94.5,
            "AtsTfidfBm25MatchZeroDowntime_section_weight_boost_Probe_014"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_015",
            "synonym_ontology_staffreview",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            163,
            1,
            1.9,
            89.8,
            "AtsTfidfBm25MatchStaffReview_synonym_ontology_Probe_015"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_016",
            "ngram_skill_stem_edgeboundary",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            205,
            2,
            2.05,
            83.9,
            "AtsTfidfBm25MatchEdgeBoundary_ngram_skill_stem_Probe_016"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_017",
            "jd_must_have_recall_faultrecovery",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            190,
            3,
            2.2,
            75.2,
            "AtsTfidfBm25MatchFaultRecovery_jd_must_have_recall_Probe_017"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_018",
            "acronym_expansion_shardrebalance",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            20,
            4,
            1.0,
            93.8,
            "AtsTfidfBm25MatchShardRebalance_acronym_expansion_Probe_018"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_019",
            "section_weight_boost_lockcontention",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            38,
            5,
            1.15,
            90.8,
            "AtsTfidfBm25MatchLockContention_section_weight_boost_Probe_019"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_020",
            "synonym_ontology_invariantaudit",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            70,
            1,
            1.3,
            86.1,
            "AtsTfidfBm25MatchInvariantAudit_synonym_ontology_Probe_020"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_021",
            "ngram_skill_stem_failoverdrill",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            108,
            2,
            1.45,
            91.2,
            "AtsTfidfBm25MatchFailoverDrill_ngram_skill_stem_Probe_021"
        ));
        return batch;
    }

    private static List<AtsTfidfBm25MatchScenarioSpec> loadPhaseTwoEntries() {
        List<AtsTfidfBm25MatchScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_022",
            "jd_must_have_recall_lockcontention",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            215,
            3,
            1.6,
            78.0,
            "AtsTfidfBm25MatchLockContention_jd_must_have_recall_Probe_022"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_023",
            "acronym_expansion_invariantaudit",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "EdgeSecurity_AtsTfidfBm25Match",
            45,
            4,
            1.75,
            96.0,
            "AtsTfidfBm25MatchInvariantAudit_acronym_expansion_Probe_023"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_024",
            "section_weight_boost_failoverdrill",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "CorePlatform_AtsTfidfBm25Match",
            63,
            5,
            1.9,
            93.6,
            "AtsTfidfBm25MatchFailoverDrill_section_weight_boost_Probe_024"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_025",
            "synonym_ontology_productiontrace",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            95,
            1,
            2.05,
            88.9,
            "AtsTfidfBm25MatchProductionTrace_synonym_ontology_Probe_025"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_026",
            "ngram_skill_stem_baseline",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "StreamIngest_AtsTfidfBm25Match",
            133,
            2,
            2.2,
            84.2,
            "AtsTfidfBm25MatchBaseline_ngram_skill_stem_Probe_026"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_027",
            "jd_must_have_recall_streamingload",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            175,
            3,
            1.0,
            78.3,
            "AtsTfidfBm25MatchStreamingLoad_jd_must_have_recall_Probe_027"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_028",
            "acronym_expansion_scaleout",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "EdgeSecurity_AtsTfidfBm25Match",
            245,
            4,
            1.15,
            79.4,
            "AtsTfidfBm25MatchScaleOut_acronym_expansion_Probe_028"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_029",
            "section_weight_boost_latencybudget",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "CorePlatform_AtsTfidfBm25Match",
            75,
            5,
            1.3,
            96.0,
            "AtsTfidfBm25MatchLatencyBudget_section_weight_boost_Probe_029"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_030",
            "synonym_ontology_memoryceiling",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            93,
            1,
            1.45,
            95.0,
            "AtsTfidfBm25MatchMemoryCeiling_synonym_ontology_Probe_030"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_031",
            "ngram_skill_stem_regressioncheck",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "StreamIngest_AtsTfidfBm25Match",
            125,
            2,
            1.6,
            90.3,
            "AtsTfidfBm25MatchRegressionCheck_ngram_skill_stem_Probe_031"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_032",
            "jd_must_have_recall_zerodowntime",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            163,
            3,
            1.75,
            85.6,
            "AtsTfidfBm25MatchZeroDowntime_jd_must_have_recall_Probe_032"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_033",
            "acronym_expansion_staffreview",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "EdgeSecurity_AtsTfidfBm25Match",
            205,
            4,
            1.9,
            79.7,
            "AtsTfidfBm25MatchStaffReview_acronym_expansion_Probe_033"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_034",
            "section_weight_boost_edgeboundary",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "CorePlatform_AtsTfidfBm25Match",
            190,
            5,
            2.05,
            71.0,
            "AtsTfidfBm25MatchEdgeBoundary_section_weight_boost_Probe_034"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_035",
            "synonym_ontology_faultrecovery",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            20,
            1,
            2.2,
            96.0,
            "AtsTfidfBm25MatchFaultRecovery_synonym_ontology_Probe_035"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_036",
            "ngram_skill_stem_shardrebalance",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "StreamIngest_AtsTfidfBm25Match",
            38,
            2,
            1.0,
            96.0,
            "AtsTfidfBm25MatchShardRebalance_ngram_skill_stem_Probe_036"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_037",
            "jd_must_have_recall_lockcontention",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            70,
            3,
            1.15,
            91.7,
            "AtsTfidfBm25MatchLockContention_jd_must_have_recall_Probe_037"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_038",
            "acronym_expansion_invariantaudit",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "EdgeSecurity_AtsTfidfBm25Match",
            108,
            4,
            1.3,
            87.0,
            "AtsTfidfBm25MatchInvariantAudit_acronym_expansion_Probe_038"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_039",
            "section_weight_boost_failoverdrill",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "CorePlatform_AtsTfidfBm25Match",
            150,
            5,
            1.45,
            81.1,
            "AtsTfidfBm25MatchFailoverDrill_section_weight_boost_Probe_039"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_040",
            "synonym_ontology_productiontrace",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            220,
            1,
            1.6,
            72.4,
            "AtsTfidfBm25MatchProductionTrace_synonym_ontology_Probe_040"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_041",
            "ngram_skill_stem_baseline",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "StreamIngest_AtsTfidfBm25Match",
            50,
            2,
            1.75,
            91.0,
            "AtsTfidfBm25MatchBaseline_ngram_skill_stem_Probe_041"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_042",
            "jd_must_have_recall_streamingload",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            68,
            3,
            1.9,
            96.0,
            "AtsTfidfBm25MatchStreamingLoad_jd_must_have_recall_Probe_042"
        ));
        return batch;
    }

    private static List<AtsTfidfBm25MatchScenarioSpec> loadPhaseThreeEntries() {
        List<AtsTfidfBm25MatchScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_043",
            "acronym_expansion_productiontrace",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            133,
            4,
            2.05,
            89.8,
            "AtsTfidfBm25MatchProductionTrace_acronym_expansion_Probe_043"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_044",
            "section_weight_boost_baseline",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            175,
            5,
            2.2,
            83.9,
            "AtsTfidfBm25MatchBaseline_section_weight_boost_Probe_044"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_045",
            "synonym_ontology_streamingload",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            245,
            1,
            1.0,
            75.2,
            "AtsTfidfBm25MatchStreamingLoad_synonym_ontology_Probe_045"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_046",
            "ngram_skill_stem_scaleout",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            75,
            2,
            1.15,
            93.8,
            "AtsTfidfBm25MatchScaleOut_ngram_skill_stem_Probe_046"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_047",
            "jd_must_have_recall_latencybudget",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            93,
            3,
            1.3,
            90.8,
            "AtsTfidfBm25MatchLatencyBudget_jd_must_have_recall_Probe_047"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_048",
            "acronym_expansion_memoryceiling",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            125,
            4,
            1.45,
            86.1,
            "AtsTfidfBm25MatchMemoryCeiling_acronym_expansion_Probe_048"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_049",
            "section_weight_boost_regressioncheck",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            163,
            5,
            1.6,
            91.2,
            "AtsTfidfBm25MatchRegressionCheck_section_weight_boost_Probe_049"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_050",
            "synonym_ontology_zerodowntime",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            205,
            1,
            1.75,
            85.3,
            "AtsTfidfBm25MatchZeroDowntime_synonym_ontology_Probe_050"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_051",
            "ngram_skill_stem_staffreview",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            190,
            2,
            1.9,
            76.6,
            "AtsTfidfBm25MatchStaffReview_ngram_skill_stem_Probe_051"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_052",
            "jd_must_have_recall_edgeboundary",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            20,
            3,
            2.05,
            95.2,
            "AtsTfidfBm25MatchEdgeBoundary_jd_must_have_recall_Probe_052"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_053",
            "acronym_expansion_faultrecovery",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            38,
            4,
            2.2,
            92.2,
            "AtsTfidfBm25MatchFaultRecovery_acronym_expansion_Probe_053"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_054",
            "section_weight_boost_shardrebalance",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            70,
            5,
            1.0,
            87.5,
            "AtsTfidfBm25MatchShardRebalance_section_weight_boost_Probe_054"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_055",
            "synonym_ontology_lockcontention",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            108,
            1,
            1.15,
            82.8,
            "AtsTfidfBm25MatchLockContention_synonym_ontology_Probe_055"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_056",
            "ngram_skill_stem_invariantaudit",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            150,
            2,
            1.3,
            86.7,
            "AtsTfidfBm25MatchInvariantAudit_ngram_skill_stem_Probe_056"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_057",
            "jd_must_have_recall_failoverdrill",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            220,
            3,
            1.45,
            78.0,
            "AtsTfidfBm25MatchFailoverDrill_jd_must_have_recall_Probe_057"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_058",
            "acronym_expansion_productiontrace",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            50,
            4,
            1.6,
            96.0,
            "AtsTfidfBm25MatchProductionTrace_acronym_expansion_Probe_058"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_059",
            "section_weight_boost_baseline",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            68,
            5,
            1.75,
            93.6,
            "AtsTfidfBm25MatchBaseline_section_weight_boost_Probe_059"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_060",
            "synonym_ontology_streamingload",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            100,
            1,
            1.9,
            88.9,
            "AtsTfidfBm25MatchStreamingLoad_synonym_ontology_Probe_060"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_061",
            "ngram_skill_stem_scaleout",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            138,
            2,
            2.05,
            84.2,
            "AtsTfidfBm25MatchScaleOut_ngram_skill_stem_Probe_061"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_062",
            "jd_must_have_recall_latencybudget",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            180,
            3,
            2.2,
            78.3,
            "AtsTfidfBm25MatchLatencyBudget_jd_must_have_recall_Probe_062"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_063",
            "acronym_expansion_memoryceiling",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            250,
            4,
            1.0,
            79.4,
            "AtsTfidfBm25MatchMemoryCeiling_acronym_expansion_Probe_063"
        ));
        return batch;
    }

    private static List<AtsTfidfBm25MatchScenarioSpec> loadPhaseFourEntries() {
        List<AtsTfidfBm25MatchScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_064",
            "section_weight_boost_scaleout",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            93,
            5,
            1.15,
            96.0,
            "AtsTfidfBm25MatchScaleOut_section_weight_boost_Probe_064"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_065",
            "synonym_ontology_latencybudget",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "StreamIngest_AtsTfidfBm25Match",
            125,
            1,
            1.3,
            91.7,
            "AtsTfidfBm25MatchLatencyBudget_synonym_ontology_Probe_065"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_066",
            "ngram_skill_stem_memoryceiling",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            163,
            2,
            1.45,
            87.0,
            "AtsTfidfBm25MatchMemoryCeiling_ngram_skill_stem_Probe_066"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_067",
            "jd_must_have_recall_regressioncheck",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "EdgeSecurity_AtsTfidfBm25Match",
            205,
            3,
            1.6,
            81.1,
            "AtsTfidfBm25MatchRegressionCheck_jd_must_have_recall_Probe_067"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_068",
            "acronym_expansion_zerodowntime",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "CorePlatform_AtsTfidfBm25Match",
            190,
            4,
            1.75,
            72.4,
            "AtsTfidfBm25MatchZeroDowntime_acronym_expansion_Probe_068"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_069",
            "section_weight_boost_staffreview",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            20,
            5,
            1.9,
            91.0,
            "AtsTfidfBm25MatchStaffReview_section_weight_boost_Probe_069"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_070",
            "synonym_ontology_edgeboundary",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "StreamIngest_AtsTfidfBm25Match",
            38,
            1,
            2.05,
            96.0,
            "AtsTfidfBm25MatchEdgeBoundary_synonym_ontology_Probe_070"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_071",
            "ngram_skill_stem_faultrecovery",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            70,
            2,
            2.2,
            93.1,
            "AtsTfidfBm25MatchFaultRecovery_ngram_skill_stem_Probe_071"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_072",
            "jd_must_have_recall_shardrebalance",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "EdgeSecurity_AtsTfidfBm25Match",
            108,
            3,
            1.0,
            88.4,
            "AtsTfidfBm25MatchShardRebalance_jd_must_have_recall_Probe_072"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_073",
            "acronym_expansion_lockcontention",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "CorePlatform_AtsTfidfBm25Match",
            150,
            4,
            1.15,
            82.5,
            "AtsTfidfBm25MatchLockContention_acronym_expansion_Probe_073"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_074",
            "section_weight_boost_invariantaudit",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            220,
            5,
            1.3,
            73.8,
            "AtsTfidfBm25MatchInvariantAudit_section_weight_boost_Probe_074"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_075",
            "synonym_ontology_failoverdrill",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "StreamIngest_AtsTfidfBm25Match",
            50,
            1,
            1.45,
            92.4,
            "AtsTfidfBm25MatchFailoverDrill_synonym_ontology_Probe_075"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_076",
            "ngram_skill_stem_productiontrace",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            68,
            2,
            1.6,
            89.4,
            "AtsTfidfBm25MatchProductionTrace_ngram_skill_stem_Probe_076"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_077",
            "jd_must_have_recall_baseline",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "EdgeSecurity_AtsTfidfBm25Match",
            100,
            3,
            1.75,
            94.5,
            "AtsTfidfBm25MatchBaseline_jd_must_have_recall_Probe_077"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_078",
            "acronym_expansion_streamingload",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "CorePlatform_AtsTfidfBm25Match",
            138,
            4,
            1.9,
            89.8,
            "AtsTfidfBm25MatchStreamingLoad_acronym_expansion_Probe_078"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_079",
            "section_weight_boost_scaleout",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            180,
            5,
            2.05,
            83.9,
            "AtsTfidfBm25MatchScaleOut_section_weight_boost_Probe_079"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_080",
            "synonym_ontology_latencybudget",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "StreamIngest_AtsTfidfBm25Match",
            250,
            1,
            2.2,
            75.2,
            "AtsTfidfBm25MatchLatencyBudget_synonym_ontology_Probe_080"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_081",
            "ngram_skill_stem_memoryceiling",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "FinTechLedger_AtsTfidfBm25Match",
            80,
            2,
            1.0,
            93.8,
            "AtsTfidfBm25MatchMemoryCeiling_ngram_skill_stem_Probe_081"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_082",
            "jd_must_have_recall_regressioncheck",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "EdgeSecurity_AtsTfidfBm25Match",
            98,
            3,
            1.15,
            90.8,
            "AtsTfidfBm25MatchRegressionCheck_jd_must_have_recall_Probe_082"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_083",
            "acronym_expansion_zerodowntime",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "CorePlatform_AtsTfidfBm25Match",
            130,
            4,
            1.3,
            86.1,
            "AtsTfidfBm25MatchZeroDowntime_acronym_expansion_Probe_083"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_084",
            "section_weight_boost_staffreview",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "AutonomousML_AtsTfidfBm25Match",
            168,
            5,
            1.45,
            91.2,
            "AtsTfidfBm25MatchStaffReview_section_weight_boost_Probe_084"
        ));
        return batch;
    }

    private static List<AtsTfidfBm25MatchScenarioSpec> loadPhaseFiveEntries() {
        List<AtsTfidfBm25MatchScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_085",
            "synonym_ontology_regressioncheck",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            190,
            1,
            1.6,
            78.0,
            "AtsTfidfBm25MatchRegressionCheck_synonym_ontology_Probe_085"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_086",
            "ngram_skill_stem_zerodowntime",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            20,
            2,
            1.75,
            96.0,
            "AtsTfidfBm25MatchZeroDowntime_ngram_skill_stem_Probe_086"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_087",
            "jd_must_have_recall_staffreview",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            38,
            3,
            1.9,
            93.6,
            "AtsTfidfBm25MatchStaffReview_jd_must_have_recall_Probe_087"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_088",
            "acronym_expansion_edgeboundary",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            70,
            4,
            2.05,
            88.9,
            "AtsTfidfBm25MatchEdgeBoundary_acronym_expansion_Probe_088"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_089",
            "section_weight_boost_faultrecovery",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            108,
            5,
            2.2,
            84.2,
            "AtsTfidfBm25MatchFaultRecovery_section_weight_boost_Probe_089"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_090",
            "synonym_ontology_shardrebalance",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            150,
            1,
            1.0,
            78.3,
            "AtsTfidfBm25MatchShardRebalance_synonym_ontology_Probe_090"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_091",
            "ngram_skill_stem_lockcontention",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            220,
            2,
            1.15,
            79.4,
            "AtsTfidfBm25MatchLockContention_ngram_skill_stem_Probe_091"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_092",
            "jd_must_have_recall_invariantaudit",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            50,
            3,
            1.3,
            96.0,
            "AtsTfidfBm25MatchInvariantAudit_jd_must_have_recall_Probe_092"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_093",
            "acronym_expansion_failoverdrill",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            68,
            4,
            1.45,
            95.0,
            "AtsTfidfBm25MatchFailoverDrill_acronym_expansion_Probe_093"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_094",
            "section_weight_boost_productiontrace",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            100,
            5,
            1.6,
            90.3,
            "AtsTfidfBm25MatchProductionTrace_section_weight_boost_Probe_094"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_095",
            "synonym_ontology_baseline",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            138,
            1,
            1.75,
            85.6,
            "AtsTfidfBm25MatchBaseline_synonym_ontology_Probe_095"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_096",
            "ngram_skill_stem_streamingload",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            180,
            2,
            1.9,
            79.7,
            "AtsTfidfBm25MatchStreamingLoad_ngram_skill_stem_Probe_096"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_097",
            "jd_must_have_recall_scaleout",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            250,
            3,
            2.05,
            71.0,
            "AtsTfidfBm25MatchScaleOut_jd_must_have_recall_Probe_097"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_098",
            "acronym_expansion_latencybudget",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            80,
            4,
            2.2,
            96.0,
            "AtsTfidfBm25MatchLatencyBudget_acronym_expansion_Probe_098"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_099",
            "section_weight_boost_memoryceiling",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            98,
            5,
            1.0,
            96.0,
            "AtsTfidfBm25MatchMemoryCeiling_section_weight_boost_Probe_099"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_100",
            "synonym_ontology_regressioncheck",
            "O_N_LINEAR_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            130,
            1,
            1.15,
            91.7,
            "AtsTfidfBm25MatchRegressionCheck_synonym_ontology_Probe_100"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_ngram_skill_stem_101",
            "ngram_skill_stem_zerodowntime",
            "O_N_LOG_N_ATSTFIDFBM25MATCH",
            "DevProductivity_AtsTfidfBm25Match",
            168,
            2,
            1.3,
            87.0,
            "AtsTfidfBm25MatchZeroDowntime_ngram_skill_stem_Probe_101"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_jd_must_have_recall_102",
            "jd_must_have_recall_staffreview",
            "O_N_SQRT_N_ATSTFIDFBM25MATCH",
            "RealTimeAds_AtsTfidfBm25Match",
            125,
            3,
            1.45,
            81.1,
            "AtsTfidfBm25MatchStaffReview_jd_must_have_recall_Probe_102"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_acronym_expansion_103",
            "acronym_expansion_edgeboundary",
            "O_N_2_QUAD_ATSTFIDFBM25MATCH",
            "DistributedKV_AtsTfidfBm25Match",
            195,
            4,
            1.6,
            72.4,
            "AtsTfidfBm25MatchEdgeBoundary_acronym_expansion_Probe_103"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_section_weight_boost_104",
            "section_weight_boost_faultrecovery",
            "O_1_CONST_ATSTFIDFBM25MATCH",
            "CloudInfra_AtsTfidfBm25Match",
            25,
            5,
            1.75,
            91.0,
            "AtsTfidfBm25MatchFaultRecovery_section_weight_boost_Probe_104"
        ));
        batch.add(new AtsTfidfBm25MatchScenarioSpec(
            "ats_tfidf_bm25_match_synonym_ontology_105",
            "synonym_ontology_shardrebalance",
            "O_LOG_N_ATSTFIDFBM25MATCH",
            "HyperScaleDB_AtsTfidfBm25Match",
            43,
            1,
            1.9,
            96.0,
            "AtsTfidfBm25MatchShardRebalance_synonym_ontology_Probe_105"
        ));
        return batch;
    }

    public double computeAtsTfidfBm25MatchNgramSkillStemMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for AtsTfidfBm25Match.ngram_skill_stem");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeAtsTfidfBm25MatchJdMustHaveRecallMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for AtsTfidfBm25Match.jd_must_have_recall");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeAtsTfidfBm25MatchAcronymExpansionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for AtsTfidfBm25Match.acronym_expansion");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeAtsTfidfBm25MatchSectionWeightBoostMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for AtsTfidfBm25Match.section_weight_boost");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeAtsTfidfBm25MatchSynonymOntologyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for AtsTfidfBm25Match.synonym_ontology");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
