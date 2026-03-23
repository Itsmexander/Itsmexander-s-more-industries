package xpp.moreIndustry;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.econ.CommoditySpecAPI;
import com.fs.starfarer.api.campaign.econ.Industry;
import com.fs.starfarer.api.impl.campaign.econ.impl.BaseIndustry;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import com.fs.starfarer.api.util.Misc;
import java.awt.Color;

public class Access_ports extends BaseIndustry {
    private float access = 0.3F;
    private String fakeAccess = "30%";

    public void apply() {
        super.apply(true);
        int size = this.market.getSize();
        this.demand("crew", size - 1, "Base value for colony size");
        this.demand("heavy_machinery", size - 2, "Base value for colony size");
        this.demand("supplies", size - 2, "Base value for colony size");
        this.demand("ships", size - 2, "Base value for colony size");
        if (this.isFunctional()) {
            this.market.getAccessibilityMod().modifyFlat(this.getModId(0), this.access, "Distributed Ports");
        }

    }

    @Override
    public void unapply() {
        super.unapply();
        this.market.getAccessibilityMod().unmodify(this.getModId(0));
    }

    @Override
    protected boolean hasPostDemandSection(boolean hasDemand, Industry.IndustryTooltipMode mode) {
        return mode != IndustryTooltipMode.NORMAL || this.isFunctional();
    }

    @Override
    protected void addPostDemandSection(TooltipMakerAPI tooltip, boolean hasDemand, Industry.IndustryTooltipMode mode) {
        if (mode != IndustryTooltipMode.NORMAL || this.isFunctional()) {
            this.addAccessPostDemandSection(tooltip, mode);
        }

    }

    protected void addAccessPostDemandSection(TooltipMakerAPI tooltip, Industry.IndustryTooltipMode mode) {
        Color h = Misc.getHighlightColor();
        float opad = 10.0F;
        tooltip.addPara("Accessibility Bonus: %s", opad, h, new String[]{this.fakeAccess});
    }

    @Override
    protected void addAlphaCoreDescription(TooltipMakerAPI tooltip, Industry.AICoreDescriptionMode mode) {
        float opad = 10.0F;
        Color highlight = Misc.getHighlightColor();
        String pre = "Alpha-level AI core currently assigned. ";
        if (mode == AICoreDescriptionMode.MANAGE_CORE_DIALOG_LIST || mode == AICoreDescriptionMode.INDUSTRY_TOOLTIP) {
            pre = "Alpha-level AI core. ";
        }

        String aStr = Math.round(50.0F) + "%";
        if (mode == AICoreDescriptionMode.INDUSTRY_TOOLTIP) {
            CommoditySpecAPI coreSpec = Global.getSettings().getCommoditySpec(this.aiCoreId);
            TooltipMakerAPI text = tooltip.beginImageWithText(coreSpec.getIconName(), 48.0F);
            text.addPara(pre + "Reduces upkeep cost by %s. Reduces demand by %s unit. " + "Increases accessibility by %s.", 0.0F, highlight, new String[]{(int)((1.0F - UPKEEP_MULT) * 100.0F) + "%", "" + DEMAND_REDUCTION, aStr});
            tooltip.addImageWithText(opad);
        } else {
            tooltip.addPara(pre + "Reduces upkeep cost by %s. Reduces demand by %s unit. " + "Increases accessibility by %s.", opad, highlight, new String[]{(int)((1.0F - UPKEEP_MULT) * 100.0F) + "%", "" + DEMAND_REDUCTION, aStr});
        }

    }

    @Override
    protected void applyAlphaCoreModifiers() {
        this.access = 0.5F;
        this.fakeAccess = "50%";
    }

    @Override
    protected void applyNoAICoreModifiers() {
        this.access = 0.3F;
        this.fakeAccess = "30%";
    }
}
