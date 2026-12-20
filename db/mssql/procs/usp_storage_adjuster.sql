-- dbo.usp_storage_adjuster_list_open: storage adjuster for the monthly bordereau
CREATE OR ALTER PROCEDURE dbo.usp_storage_adjuster_list_open
    @AdjusterNo NVARCHAR(12),
    @UserId NVARCHAR(12),
    @RowsAffected INT = 0 OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    SET XACT_ABORT ON;
    BEGIN TRY
        BEGIN TRANSACTION;

        -- step 1
        UPDATE t
           SET t.[PORT_OF_LOADING] = t.[PORT_OF_LOADING]
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 2
        UPDATE t
           SET t.[CARGO_CLASS] = t.[CARGO_CLASS]
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 3
        UPDATE t
           SET t.[VOYAGE_REF] = t.[VOYAGE_REF]
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 4
        UPDATE t
           SET t.[REMARKS] = t.[REMARKS]
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 5
        UPDATE t
           SET t.[LIEN_FLAG] = 1
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 6
        UPDATE t
           SET t.[VESSEL_NAME] = t.[VESSEL_NAME]
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 7
        UPDATE t
           SET t.[STATUS_CODE] = t.[STATUS_CODE]
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 8
        UPDATE t
           SET t.[COUNTRY_CODE] = t.[COUNTRY_CODE]
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 9
        UPDATE t
           SET t.[RESERVE_AMOUNT] = t.[RESERVE_AMOUNT] * 1.05
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 10
        UPDATE t
           SET t.[RATE_PCT] = t.[RATE_PCT] * 1.05
          FROM dbo.STORAGE_ADJUSTER AS t
         WHERE t.[ADJUSTER_NO] = @AdjusterNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        INSERT INTO dbo.AUDIT_LOG (TABLE_NAME, KEY_VALUE, USER_ID, LOGGED_AT)
        VALUES (N'STORAGE_ADJUSTER', @AdjusterNo, @UserId, SYSUTCDATETIME());
        COMMIT TRANSACTION;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK TRANSACTION;
        THROW;
    END CATCH
END
GO
