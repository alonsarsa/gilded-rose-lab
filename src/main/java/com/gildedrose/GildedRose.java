package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    private boolean qualityGreaterThanN(Item item, int n){
        return item.quality>n;
    }


    private boolean qualityLessThanN(Item item, int n){
        return item.quality<n;
    }

    private boolean sellInLessThanN(Item item, int n){
        return item.sellIn<n;
    }

    private boolean isName(Item item, String name){
        return item.name.equals(name);
    }

    public static final String AGED_BRIE_TYPE = "Aged Brie";
    public static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    public static final String BACKSTAGE = "Backstage passes to a TAFKAL80ETC concert";


    public void updateQualityandSellIn() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (!isName(item, AGED_BRIE_TYPE)
                    && !isName(item,BACKSTAGE)) {
                if (qualityGreaterThanN(item,0)) {
                    if (!isName(item,SULFURAS)) {
                        item.quality = item.quality - 1;
                    }
                }
            } else {
                if (qualityLessThanN(item, 50)) {
                    item.quality = item.quality + 1; //Brie

                    if (isName(item,BACKSTAGE)) {
                        if (sellInLessThanN(item,11)) {
                            if (item.quality < 50) {
                                item.quality = item.quality + 1;
                            }
                        }

                        if (sellInLessThanN(item,6)) {
                            if (qualityLessThanN(item,50)) {
                                item.quality = item.quality + 1;
                            }
                        }
                    }
                }
            }

            if (!isName(item,SULFURAS)) {
                item.sellIn = item.sellIn - 1;
            }

            if (sellInLessThanN(item,0)) {
                if (!isName(item,AGED_BRIE_TYPE)) {
                    if (!isName(item,BACKSTAGE)) {
                        if (qualityGreaterThanN(item, 0)) {
                            if (!item.name.equals(SULFURAS)) {
                                item.quality = item.quality - 1;
                            }
                        }
                    } else {
                        item.quality = item.quality - item.quality;
                    }
                } else {
                    if (qualityLessThanN(item, 50)) {
                        item.quality = item.quality + 1;
                    }
                }
            }
        }
    }
}
