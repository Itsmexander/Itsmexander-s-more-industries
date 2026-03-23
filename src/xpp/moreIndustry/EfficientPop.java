package xpp.moreIndustry;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.econ.CommoditySpecAPI;
import com.fs.starfarer.api.campaign.econ.Industry;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import com.fs.starfarer.api.campaign.econ.MarketImmigrationModifier;
import com.fs.starfarer.api.combat.MutableStat;
import com.fs.starfarer.api.impl.campaign.econ.impl.BaseIndustry;
import com.fs.starfarer.api.impl.campaign.population.PopulationComposition;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import java.awt.Color;

public class EfficientPop extends BaseIndustry implements MarketImmigrationModifier {
    private int popPenalty = -5;
    private int stab = -3;

    public void apply() {
        super.apply(true);
        int size = this.market.getSize();
        this.supply("organs", size, "Base value for colony size");
        this.supply("food", size - 3, "Base value for colony size");
        this.market.getStability().modifyFlat(this.getModId(), (float)this.stab, this.getNameForModifier());
        if (!this.isFunctional()) {
            this.supply.clear();
            this.market.getStability().unmodify(this.getNameForModifier());
        }

    }

    public void unapply() {
        super.unapply();
        this.unmodifyStabilityWithBaseMod();
    }

    protected boolean hasPostDemandSection(boolean hasDemand, Industry.IndustryTooltipMode mode) {
        return mode != IndustryTooltipMode.NORMAL || this.isFunctional();
    }

    protected void addPostDemandSection(TooltipMakerAPI tooltip, boolean hasDemand, Industry.IndustryTooltipMode mode) {
        if (mode != IndustryTooltipMode.NORMAL || this.isFunctional()) {
            this.addPopulationPostDemandSection(tooltip, mode);
        }

    }

    protected void addPopulationPostDemandSection(TooltipMakerAPI tooltip, Industry.IndustryTooltipMode mode) {
        Color h = Misc.getNegativeHighlightColor();
        float opad = 10.0F;
        MutableStat fake = new MutableStat(0.0F);
        fake.modifyFlat("2", (float)this.popPenalty, this.getNameForModifier());
        String totalStr = "" + this.popPenalty;
        float pad = 3.0F;
        tooltip.addPara("Growth penalty: %s", opad, h, new String[]{totalStr});
        tooltip.addStatModGrid(400.0F, 35.0F, opad, pad, fake, new TooltipMakerAPI.StatModValueGetter() {
            public String getPercentValue(MutableStat.StatMod mod) {
                return null;
            }

            public String getMultValue(MutableStat.StatMod mod) {
                return null;
            }

            public Color getModColor(MutableStat.StatMod mod) {
                return mod.value < 0.0F ? Misc.getNegativeHighlightColor() : null;
            }

            public String getFlatValue(MutableStat.StatMod mod) {
                return null;
            }
        });
        fake.modifyFlat("2", (float)this.stab, this.getNameForModifier());
        totalStr = "" + this.stab;
        tooltip.addPara("Stability penalty: %s", opad, h, new String[]{totalStr});
        tooltip.addStatModGrid(400.0F, 35.0F, opad, pad, fake, new TooltipMakerAPI.StatModValueGetter() {
            public String getPercentValue(MutableStat.StatMod mod) {
                return null;
            }

            public String getMultValue(MutableStat.StatMod mod) {
                return null;
            }

            public Color getModColor(MutableStat.StatMod mod) {
                return mod.value < 0.0F ? Misc.getNegativeHighlightColor() : null;
            }

            public String getFlatValue(MutableStat.StatMod mod) {
                return null;
            }
        });
    }

    public void modifyIncoming(MarketAPI market, PopulationComposition incoming) {
        if (this.isFunctional()) {
            incoming.add("harvested", (float)this.popPenalty);
            incoming.getWeight().modifyFlat(this.getModId(), (float)this.popPenalty, this.getNameForModifier());
            if ("alpha_core".equals(this.getAICoreId())) {
                incoming.getWeight().modifyFlat(this.getModId(1), (float)this.popPenalty, "Alpha core (" + this.getNameForModifier() + ")");
            }
        }

    }

    protected void addAlphaCoreDescription(TooltipMakerAPI tooltip, Industry.AICoreDescriptionMode mode) {
        float opad = 10.0F;
        Color highlight = Misc.getHighlightColor();
        String pre = "Alpha-level AI core currently assigned. ";
        if (mode == AICoreDescriptionMode.MANAGE_CORE_DIALOG_LIST || mode == AICoreDescriptionMode.INDUSTRY_TOOLTIP) {
            pre = "Alpha-level AI core. ";
        }

        String popFake = "-5";
        String stabFake = "-2";
        if (mode == AICoreDescriptionMode.INDUSTRY_TOOLTIP) {
            CommoditySpecAPI coreSpec = Global.getSettings().getCommoditySpec(this.aiCoreId);
            TooltipMakerAPI text = tooltip.beginImageWithText(coreSpec.getIconName(), 48.0F);
            text.addPara(pre + "Reduces upkeep cost by %s. Reduces demand by %s unit. " + "Reduces stability penalty to %s." + "Reduced growth penalty to %s", 0.0F, highlight, new String[]{(int)((1.0F - UPKEEP_MULT) * 100.0F) + "%", "" + DEMAND_REDUCTION, stabFake, popFake});
            tooltip.addImageWithText(opad);
        } else {
            tooltip.addPara(pre + "Reduces upkeep cost by %s. Reduces demand by %s unit. " + "Reduces stability penalty to %s." + "Reduced growth penalty to %s", opad, highlight, new String[]{(int)((1.0F - UPKEEP_MULT) * 100.0F) + "%", "" + DEMAND_REDUCTION, stabFake, popFake});
        }

    }

    protected void applyAlphaCoreModifiers() {
        this.popPenalty = -5;
        this.stab = -2;
    }

    protected void applyNoAICoreModifiers() {
        this.popPenalty = -10;
        this.stab = -3;
    }
}
